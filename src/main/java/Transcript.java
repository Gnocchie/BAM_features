import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Transcript {
    public final String id;
    public final String chr;
    public final char strand;

    public final List<Exon> exons = new ArrayList<>();

    public Transcript(String id, String chr, char strand) {
        this.id = id;
        this.chr = chr;
        this.strand = strand;
    }

    public void addExon(Exon e) {
        exons.add(e);
    }

    public void sortExons() {
        exons.sort(Comparator.comparingInt(a -> a.start));
    }
}
