import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    private List<Document> documents = new ArrayList<>();

    public void addDocument(Document doc) {
        documents.add(doc);
    }

    public void printLateFees(int days) {
        for (Document doc : documents) {
            System.out.println(
                    doc.getTitle() + " → Phạt: " +
                            doc.calculateLateFee(days) + " VND"
            );
        }
    }
}
