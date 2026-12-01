/* 플레이어: 위치, 체력, 열쇠 수, 이동 횟수를 가진다.
   데이터는 메서드를 통해서만 변경한다. */
public class Player extends GraphicsObject {
    public static final int MAX_HP = 100;

    private int hp = MAX_HP;
    private int keys = 0;
    private int moves = 0;

    public Player(int row, int col) { super(col, row); }

    public int getRow() { return (int) getY(); }
    public int getCol() { return (int) getX(); }
    public int getHp() { return hp; }
    public int getKeys() { return keys; }
    public int getMoves() { return moves; }

    /* 실제로 한 칸 이동했을 때만 호출되며, 이동 횟수를 1 늘린다. */
    public void moveTo(int row, int col) {
        setY(row);
        setX(col);
        moves++;
    }

    /* 체력을 줄인다. 0보다 작아지지 않는다. */
    public void damage(int amount) { hp = Math.max(0, hp - amount); }

    public void addKey() { keys++; }

    /* 열쇠가 있으면 1개 사용하고 true, 없으면 false */
    public boolean useKey() {
        if (keys == 0) return false;
        keys--;
        return true;
    }

    @Override
    public void draw() { System.out.print('P'); }

    @Override
    public double getArea() { return 1.0; }
}
