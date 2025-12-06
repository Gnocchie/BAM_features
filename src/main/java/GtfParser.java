import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class GtfParser {

    private final String gtfPath;

    private final Map<String, Gene> idToGene = new HashMap<>();
    private final Map<String, Transcript> idToTr = new HashMap<>();

    public GtfParser(String gtfPath) {
        this.gtfPath = gtfPath;
    }
    public void parseGtf() {
        try (BufferedReader br = new BufferedReader(new FileReader(gtfPath))) {
            String line;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("#") || line.trim().isEmpty()) {
                    continue;
                }

                String[] c = line.split("\t");
                if (c.length < 9) continue;

                String chr = c[0];
                String type = c[2];
                int start = Integer.parseInt(c[3]);
                int end = Integer.parseInt(c[4]);
                char strand = c[6].charAt(0);
                String attr = c[8];

                String geneId = parseAttr(attr, "gene_id");
                String transcriptId = parseAttr(attr, "transcript_id");
                String geneBiotype = parseAttr(attr, "gene_biotype");

                if (geneId == null) continue;
                Gene gene = idToGene.computeIfAbsent(geneId, id -> new Gene(id, chr, strand, geneBiotype));
                gene.start = Math.min(gene.start, start);
                gene.end = Math.max(gene.end, end);

                if ("exon".equals(type)) {
                    if (transcriptId == null) continue;

                    Transcript tr = idToTr.computeIfAbsent(transcriptId, id -> {
                        Transcript t = new Transcript(id, chr, strand);
                        gene.addTranscript(t);
                        return t;
                    });
                    tr.addExon(new Exon(start, end));
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not read GTF: " + gtfPath, e);
        }

        for (Gene g : idToGene.values()) {
            g.finalizeTranscripts();
        }
    }

    private static String parseAttr(String attrs, String key) {
        int i = attrs.indexOf(key);
        if (i < 0) return null;
        int q1 = attrs.indexOf('"', i);
        if (q1 < 0) return null;
        int q2 = attrs.indexOf('"', q1 + 1);
        if (q2 < 0) return null;
        return attrs.substring(q1 + 1, q2);
    }

    public Map<String, Transcript> getIdToTr() {
        return idToTr;
    }

    public Map<String, Gene> getIdToGene() {
        return idToGene;
    }
}
