/* Front end: 한 칸의 문자만 출력한다.
   함정은 밟기 전까지 통로('.')처럼 보이고, 한 번 밟으면 'T'로 드러난다. */
public class Trap extends GraphicsObject {
	private static final int DAMAGE = 20;
    private boolean revealed = false;   // 플레이어가 밟았는지 여부

    public Trap(int row, int col) { super(col, row); }

    /* GameManager.move()가 함정을 밟았을 때 호출한다. */
    public void hit(Player player) {
    	revealed = true;  //밟은 함정을 드러낸다.
    	player.damage(DAMAGE);
    }

    public boolean isRevealed() { return revealed; }

    @Override
    public void draw() { System.out.print(revealed ? 'T' : '.'); }

    // 미로 요소는 논리적으로 한 칸을 차지한다. 게임 규칙에는 사용하지 않는다.
    @Override
    public double getArea() { return 1.0; }
}
