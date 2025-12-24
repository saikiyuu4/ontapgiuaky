public class Main {
    public static void main(String[] args) {

        // Tạo thành viên
        Member m1 = new Member("M001", "Nguyen Van A");
        m1.setBooksBorrowed(2);

        // Tạo sách
        Document b1 = new PrintedBook("P01", "Java OOP", "Author A", 1.2);
        Document b2 = new EBook("E01", "AI Basics", "Author B", 15.5);

        // Mượn sách
        LoanRecord loan = new LoanRecord(m1, b1);
        loan.displayLoanInfo();
        System.out.println("Tiền phạt (3 ngày): " +
                loan.calculateTotalCost(3));

        // Robot di chuyển
        BookRobot robot = new BookRobot();
        robot.moveUp();
        robot.moveRight();
        robot.moveDown();

        // Quản lý thư viện
        LibraryManager manager = new LibraryManager();
        manager.addDocument(b1);
        manager.addDocument(b2);

        System.out.println("\nDanh sách tiền phạt sau 5 ngày:");
        manager.printLateFees(5);
    }
}
