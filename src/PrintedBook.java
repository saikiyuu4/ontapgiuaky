public class PrintedBook extends Document {
    private double weight;

    public PrintedBook(String id, String title, String author, double weight) {
        super(id, title, author);
        this.weight = weight;
    }

    @Override
    public int calculateLateFee(int days) {
        return days * 5000;
    }

    @Override
    public String toString() {
        return "PrintedBook[Title=" + title + ", Author=" + author +
                ", Weight=" + weight + "kg]";
    }
}
