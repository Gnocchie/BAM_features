import java.util.HashMap;

public class BamFeatures {
    public static void main(String[] args) {
        CommandLineOptions cmd = new CommandLineOptions(args);
        GtfParser gtfParser = new GtfParser(cmd.getGtfPath());
        gtfParser.parseGtf();

        HashMap<String, Gene> idToGene = (HashMap<String, Gene>) gtfParser.getIdToGene();
        HashMap<String, Transcript> idToTr = (HashMap<String, Transcript>) gtfParser.getIdToTr();
        gtfParser = null;

        // BAM reader

        //

    }
}
