import htsjdk.samtools.*;

import java.io.File;
import java.io.FileNotFoundException;

public class BamReader {
    String bamPath;
    public BamReader(String bamPath){
        this.bamPath = bamPath;
    }
    public void readBam() throws FileNotFoundException {
        SamReaderFactory factory = SamReaderFactory.makeDefault()
                .validationStringency(ValidationStringency.SILENT);

        SamReader reader = factory.open(new File(bamPath));

        for (SAMRecord rec : reader){
            rec.getReadName();
            rec.getNotPrimaryAlignmentFlag();
            rec.getReferenceName();
            rec.getReadPairedFlag();
            rec.getReadNegativeStrandFlag();
            rec.getMateUnmappedFlag();
            rec.getFirstOfPairFlag();
        }
    }

}
