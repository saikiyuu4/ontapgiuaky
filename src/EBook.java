public class EBook extends Document {
    private double fileSize;

    public EBook(String id, String title, String author, double fileSize) {
        super(id, title, author);
        this.fileSize = fileSize;
    }

    @Override
    public int calculateLateFee(int days) {
        return days * 2000;
    }

    @Override
    public String toString() {
        return "EBook[Title=" + title + ", Author=" + author +
                ", Size=" + fileSize + "MB]";
    }
}
