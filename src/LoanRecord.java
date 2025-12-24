public class LoanRecord {
    private Member member;
    private Document document;

    public LoanRecord(Member member, Document document) {
        this.member = member;
        this.document = document;
    }

    public void displayLoanInfo() {
        System.out.println(
                "Thành viên " + member.getName() +
                        " đang mượn cuốn sách " + document.getTitle()
        );
    }

    public int calculateTotalCost(int daysLate) {
        return document.calculateLateFee(daysLate);
    }
}
