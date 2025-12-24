public abstract class Document {
    protected String id;
    protected String title;
    protected String author;

    public Document(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public abstract int calculateLateFee(int days);
}
