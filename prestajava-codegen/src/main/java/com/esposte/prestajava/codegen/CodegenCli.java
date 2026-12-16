package com.esposte.prestajava.codegen;

import org.apache.commons.cli.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.regex.Pattern;

/**
 * CLI entry point for the PrestaJava code generator.
 *
 * <pre>
 * # Single resource from live shop
 * java -jar prestajava-codegen.jar \
 *   --url https://myshop.com --key MYKEY \
 *   --resource products \
 *   --package com.myapp.entities \
 *   --output src/main/java/
 *
 * # Single resource from local schema file
 * java -jar prestajava-codegen.jar \
 *   --schema schemas/product-blank.xml \
 *   --resource products \
 *   --package com.myapp.entities \
 *   --output src/main/java/
 *
 * # All resources from live shop
 * java -jar prestajava-codegen.jar \
 *   --url https://myshop.com --key MYKEY \
 *   --all \
 *   --package com.myapp.entities \
 *   --output src/main/java/
 * </pre>
 */
public class CodegenCli {

    /** Resource names become class names, file names and string literals in generated code. */
    private static final Pattern RESOURCE_NAME = Pattern.compile("[a-z][a-z0-9_]*+");
    // Possessive quantifiers: no backtracking, so long inputs cannot blow the stack.
    private static final Pattern PACKAGE_NAME =
            Pattern.compile("[A-Za-z_]\\w*+(?:\\.[A-Za-z_]\\w*+)*+");
    static final String API_KEY_ENV = "PRESTASHOP_API_KEY";

    public static void main(String[] args) {
        int exitCode = run(args, System.getenv(API_KEY_ENV));
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    /**
     * Runs the generator and returns the process exit code (0 on success).
     * Separate from {@link #main} so it can be tested without {@code System.exit}.
     *
     * @param envApiKey value of {@value #API_KEY_ENV}, used when {@code --key} is absent
     */
    static int run(String[] args, String envApiKey) {
        Options options = buildOptions();

        CommandLine cmd;
        try {
            cmd = new DefaultParser().parse(options, args);
        } catch (ParseException e) {
            System.err.println("Error: " + e.getMessage());
            printHelp(options);
            return 1;
        }

        if (cmd.hasOption("help")) {
            printHelp(options);
            return 0;
        }

        String outputDir = cmd.getOptionValue("output", "src/main/java");
        String targetPackage = cmd.getOptionValue("package");
        if (targetPackage == null) {
            System.err.println("Error: --package is required");
            return 1;
        }
        if (!isValidPackageName(targetPackage)) {
            System.err.println("Error: invalid --package '" + targetPackage + "'");
            return 1;
        }

        // Prefer the environment variable so the key does not end up in shell history / ps output.
        String apiKey = cmd.getOptionValue("key", envApiKey);

        SchemaParser parser = new SchemaParser();
        EntityGenerator generator = new EntityGenerator();

        try {
            if (cmd.hasOption("schema")) {
                // Local file mode
                String resource = cmd.getOptionValue("resource");
                if (resource == null) {
                    System.err.println("Error: --resource is required when using --schema");
                    return 1;
                }
                Path schemaPath = Paths.get(cmd.getOptionValue("schema"));
                String schemaXml = new SchemaFetcher().fetchSchemaFromFile(schemaPath);
                generateAndWrite(schemaXml, resource, targetPackage, outputDir, parser, generator);
            } else if (cmd.hasOption("url") && apiKey != null && !apiKey.isEmpty()) {
                SchemaFetcher fetcher = new SchemaFetcher(cmd.getOptionValue("url"), apiKey);
                if (cmd.hasOption("all")) {
                    List<String> resources = fetcher.discoverResources();
                    System.out.println("Discovered " + resources.size() + " resources: " + resources);
                    for (String resource : resources) {
                        try {
                            String schemaXml = fetcher.fetchSchema(resource);
                            generateAndWrite(schemaXml, resource, targetPackage, outputDir, parser, generator);
                        } catch (Exception e) {
                            System.err.println("Warning: skipping '" + resource + "': " + e.getMessage());
                        }
                    }
                } else {
                    String resource = cmd.getOptionValue("resource");
                    if (resource == null) {
                        System.err.println("Error: --resource or --all is required");
                        return 1;
                    }
                    String schemaXml = fetcher.fetchSchema(resource);
                    generateAndWrite(schemaXml, resource, targetPackage, outputDir, parser, generator);
                }
            } else {
                System.err.println("Error: provide either --schema <file> or --url plus an API key (--key or "
                        + API_KEY_ENV + ")");
                printHelp(options);
                return 1;
            }
        } catch (IOException e) {
            System.err.println("Error reading schema file: " + e.getMessage());
            return 1;
        } catch (UncheckedIOException e) {
            System.err.println("Error: " + e.getMessage());
            return 1;
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            return 1;
        }
        return 0;
    }

    static boolean isValidResourceName(String resource) {
        return resource != null && RESOURCE_NAME.matcher(resource).matches();
    }

    static boolean isValidPackageName(String packageName) {
        return packageName != null && PACKAGE_NAME.matcher(packageName).matches();
    }

    private static void generateAndWrite(String schemaXml, String resource, String targetPackage,
                                         String outputDir, SchemaParser parser, EntityGenerator generator) {
        // Resource names may come from the remote shop (--all): reject anything that could
        // escape the output directory or inject code into the generated source.
        if (!isValidResourceName(resource)) {
            throw new IllegalArgumentException("Invalid resource name: '" + resource + "'");
        }
        List<FieldDescriptor> fields = parser.parse(resource, schemaXml);
        String source = generator.generate(targetPackage, resource, fields);
        String className = EntityGenerator.toClassName(resource);

        Path packagePath = Paths.get(outputDir,
                targetPackage.replace('.', '/'),
                className + ".java");

        try {
            Files.createDirectories(packagePath.getParent());
            try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(packagePath, StandardCharsets.UTF_8))) {
                writer.print(source);
            }
            System.out.println("Generated: " + packagePath + " (" + fields.size() + " fields)");
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to write " + packagePath + ": " + e.getMessage(), e);
        }
    }

    private static Options buildOptions() {
        Options options = new Options();
        options.addOption(Option.builder("u").longOpt("url").hasArg().desc("PrestaShop base URL").build());
        options.addOption(Option.builder("k").longOpt("key").hasArg().desc("PrestaShop API key (or set " + API_KEY_ENV + ")").build());
        options.addOption(Option.builder("r").longOpt("resource").hasArg().desc("Resource name, e.g. products").build());
        options.addOption(Option.builder("s").longOpt("schema").hasArg().desc("Path to local schema XML file").build());
        options.addOption(Option.builder("p").longOpt("package").hasArg().desc("Target Java package").build());
        options.addOption(Option.builder("o").longOpt("output").hasArg().desc("Output directory (default: src/main/java)").build());
        options.addOption(Option.builder("a").longOpt("all").desc("Generate all resources discovered from the shop").build());
        options.addOption(Option.builder("h").longOpt("help").desc("Show this help").build());
        return options;
    }

    private static void printHelp(Options options) {
        new HelpFormatter().printHelp("java -jar prestajava-codegen.jar", options, true);
    }
}
