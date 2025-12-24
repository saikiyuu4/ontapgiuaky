public class BookRobot implements Movable {
    private int x;
    private int y;

    public BookRobot() {
        this.x = 0;
        this.y = 0;
    }

    @Override
    public void moveUp() {
        y++;
        System.out.println("Moved up to (" + x + ", " + y + ")");
    }

    @Override
    public void moveDown() {
        y--;
        System.out.println("Moved down to (" + x + ", " + y + ")");
    }

    @Override
    public void moveLeft() {
        x--;
        System.out.println("Moved left to (" + x + ", " + y + ")");
    }

    @Override
    public void moveRight() {
        x++;
        System.out.println("Moved right to (" + x + ", " + y + ")");
    }
}
