import org.apache.commons.cli.*;

public class CommandLineOptions {

    private final String gtfPath;
    private final String bamPath;
    private final String outputPath;
    private final boolean frStrandGiven;
    private final boolean frStrand;

    public CommandLineOptions(String[] args) {
        Options options = new Options();

        options.addOption(Option.builder("gtf")
                .hasArg()
                .required(true)
                .desc("Path to GTF annotation file")
                .build());

        options.addOption(Option.builder("bam")
                .hasArg()
                .required(true)
                .desc("Path to input BAM file")
                .build());

        options.addOption(Option.builder("o")
                .longOpt("out")
                .hasArg()
                .required(true)
                .desc("Output TSV file")
                .build());

        options.addOption(Option.builder("frstrand")
                .hasArg()
                .required(false)
                .desc("Strandness: true/false (optional). If absent → unstranded.")
                .build());

        CommandLineParser parser = new DefaultParser();
        HelpFormatter help = new HelpFormatter();
        CommandLine cmd;

        try {
            cmd = parser.parse(options, args);

        } catch (ParseException e) {
            System.err.println("Error: " + e.getMessage());
            help.printHelp("java -jar bamfeatures.jar -gtf <gtf> -bam <bam> -o <tsv> [-frstrand true|false]", options);
            System.exit(1);
            throw new RuntimeException(e); // unreachable
        }

        this.gtfPath = cmd.getOptionValue("gtf");
        this.bamPath = cmd.getOptionValue("bam");
        this.outputPath = cmd.getOptionValue("o");

        // optional
        if (cmd.hasOption("frstrand")) {
            this.frStrandGiven = true;
            this.frStrand = Boolean.parseBoolean(cmd.getOptionValue("frstrand"));
        } else {
            this.frStrandGiven = false;
            this.frStrand = false;
        }
    }

    // Getters
    public String getGtfPath() {
        return gtfPath;
    }

    public String getBamPath() {
        return bamPath;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public boolean isFrStrandGiven() {
        return frStrandGiven;
    }

    public boolean isFrStrand() {
        return frStrand;
    }
}
