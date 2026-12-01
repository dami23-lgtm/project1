/* 문: 잠겨 있으면 'D', 열리면 'O'로 표시한다. 열린 문은 계속 통과할 수 있다. */
public class Door extends GraphicsObject {
    private boolean opened = false;

    public Door(int row, int col) { super(col, row); }

    public boolean isOpen() { return opened; }
    public void open() { opened = true; }

    @Override
    public void draw() { System.out.print(opened ? 'O' : 'D'); }

    @Override
    public double getArea() { return 1.0; }
}
