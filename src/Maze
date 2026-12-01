/* 스테이지 맵: 문자열 배열을 읽어 각 칸에 게임 요소를 배치한다.
   통로와 플레이어 시작 위치는 빈 칸(null)으로 둔다. */
public class Maze {
    private final GraphicsObject[][] cells;
    private final int rows;
    private final int cols;
    private int startRow = -1;
    private int startCol = -1;

    public Maze(String[] lines) {
        rows = lines.length;
        cols = lines[0].length();
        cells = new GraphicsObject[rows][cols];
        for (int r = 0; r < rows; r++) {
            if (lines[r].length() != cols)
                throw new IllegalArgumentException((r + 1) + "번째 줄의 길이가 다릅니다.");
            for (int c = 0; c < cols; c++) {
                char ch = lines[r].charAt(c);
                switch (ch) {
                    case '#': cells[r][c] = new Wall(r, c); break;
                    case 'E': cells[r][c] = new Exit(r, c); break;
                    case 'K': cells[r][c] = new Key(r, c); break;
                    case 'D': cells[r][c] = new Door(r, c); break;
                    case 'T': cells[r][c] = new Trap(r, c); break;
                    case 'P': startRow = r; startCol = c; break;
                    case '.': break;
                    default: throw new IllegalArgumentException("알 수 없는 맵 문자: " + ch);
                }
            }
        }
        if (startRow < 0) throw new IllegalArgumentException("맵에 시작 위치(P)가 없습니다.");
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getStartRow() { return startRow; }
    public int getStartCol() { return startCol; }

    public boolean isInside(int r, int c) { return r >= 0 && r < rows && c >= 0 && c < cols; }

    public GraphicsObject getCell(int r, int c) { return cells[r][c]; }

    /* 열쇠를 주운 칸처럼, 요소를 없애 통로로 바꾼다. */
    public void removeCell(int r, int c) { cells[r][c] = null; }
}
