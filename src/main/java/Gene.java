import java.util.*;

public class Gene {
    public final String id;
    public final String chr;
    public final char strand;
    public final String biotype;

    public int start = Integer.MAX_VALUE;
    public int end = -1;
    private final List<Transcript> transcripts = new ArrayList<>();
    public List<int[]> mergedExons = new ArrayList<>();

    public Gene(String id, String chr, char strand, String biotype) {
        this.id = id;
        this.chr = chr;
        this.strand = strand;
        this.biotype = biotype;
    }

    public void addTranscript(Transcript t) {
        transcripts.add(t);
    }

    public List<Transcript> getTranscripts() {
        return transcripts;
    }

    public void finalizeTranscripts() {
        for (Transcript t : transcripts) {
            t.sortExons();
        }

        // build merged-transcript exonic span
        mergedExons = buildMergedExons();
    }

    private List<int[]> buildMergedExons() {
        List<int[]> exons = new ArrayList<>();

        for (Transcript t : transcripts) {
            for (Exon e : t.exons) {
                exons.add(new int[]{e.start, e.end});
            }
        }
        if (exons.isEmpty()) return exons;

        exons.sort(Comparator.comparingInt(a -> a[0]));
        List<int[]> merged = new ArrayList<>();
        int[] cur = exons.get(0);

        for (int i = 1; i < exons.size(); i++) {
            int[] next = exons.get(i);
            if (next[0] <= cur[1] + 1) {
                cur[1] = Math.max(cur[1], next[1]);
            } else {
                merged.add(cur);
                cur = next;
            }
        }
        merged.add(cur);

        return merged;
    }
}
