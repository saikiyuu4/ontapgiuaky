public class Member {
    private String cardId;
    private String name;
    private int booksBorrowed;

    public Member(String cardId, String name) {
        if (cardId == null || cardId.isEmpty()) {
            throw new IllegalArgumentException("Card ID cannot be empty");
        }
        this.cardId = cardId;
        this.name = name;
        this.booksBorrowed = 0;
    }

    public String getCardId() {
        return cardId;
    }

    // Không cho sửa cardId → không có setter

    public String getName() {
        return name;
    }

    public int getBooksBorrowed() {
        return booksBorrowed;
    }

    public void setBooksBorrowed(int booksBorrowed) {
        if (booksBorrowed < 0) {
            this.booksBorrowed = 0;
        } else {
            this.booksBorrowed = booksBorrowed;
        }
    }

    @Override
    public String toString() {
        return "Member[ID=" + cardId + ", Name=" + name +
                ", BooksBorrowed=" + booksBorrowed + "]";
    }
}
