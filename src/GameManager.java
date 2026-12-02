/* 게임 규칙과 상태 관리: 이동, 아이템, 체력, 스테이지 전환을 처리한다. */
public class GameManager {
    public static final int STATUS_PLAYING=0, STATUS_STAGE_CLEAR=1, STATUS_GAME_OVER=2, STATUS_VICTORY=3;
    public static final int MOVED=0, BLOCKED_WALL=1, BLOCKED_OUT_OF_RANGE=2,
        BLOCKED_LOCKED_DOOR=3, KEY_ACQUIRED=4, DOOR_OPENED=5,
        TRAP_HIT=6, STAGE_CLEAR=7, GAME_OVER=8, VICTORY=9;
    private static final String[][] STAGES = {
        {
            "#########",
            "#P.K#..E#",
            "#T#.#.#.#",
            "#...D...#",
            "#########"
        },
        {
            "###########",
            "#P...#...E#",
            "#.##.#.##.#",
            "#.T..D....#",
            "###.##.##.#",
            "#K...#..T.#",
            "#.##.#....#",
            "#....#....#",
            "###########"
        },
        {
            "#############",
            "#P.T#..T#..E#",
            "#.#.#.#.#.#.#",
            "#K..D...#...#",
            "###.#.#.###.#",
            "#...#K..D...#",
            "#############"
        }
    };
    private Maze maze;
    private Player player;
    private int stageIndex, status;
    public void startStage(int index) 
    {
        if (index < 0 || index >= STAGES.length) throw new IllegalArgumentException("스테이지 범위 오류");
        stageIndex = index;
        maze = new Maze(STAGES[index]);
        player = new Player(maze.getStartRow(), maze.getStartCol());
        status = STATUS_PLAYING;
    }
    public void restartStage() { startStage(stageIndex); }
    public boolean nextStage() {
        if (stageIndex == STAGES.length - 1) 
        {
            return false;
        }

        // 다음 스테이지로 넘어가기 전 체력을 저장한다.
        int remainingHp = player.getHp();

        // 다음 맵과 플레이어를 초기화한다.
        startStage(stageIndex + 1);

        // 초기 체력 100에서 이전에 잃은 체력만큼 차감한다.
        player.damage(Player.MAX_HP - remainingHp);

        return true;
    }
    public Maze getMaze() { return maze; }
    public Player getPlayer() { return player; }
    public int getStatus() { return status; }
    public int getStageNumber() { return stageIndex + 1; }
    public int move(char direction) 
    {
        if (status != STATUS_PLAYING) throw new IllegalStateException("게임 진행 중이 아님");
        int row = player.getRow(), col = player.getCol();
        switch (Character.toUpperCase(direction)) 
        {
            case 'W': row--; break;
            case 'A': col--; break;
            case 'S': row++; break;
            case 'D': col++; break;
            default: throw new IllegalArgumentException("이동 명령 아님");
        }
        if (row < 0 || row >= maze.getRows() || col < 0 || col >= maze.getCols()) return BLOCKED_OUT_OF_RANGE;
        GraphicsObject target = maze.getCell(row,col);
        if (target instanceof Wall) return BLOCKED_WALL;
        if (target instanceof Door && !((Door)target).isOpen() && player.getKeys() == 0) return BLOCKED_LOCKED_DOOR;
        player.moveTo(row,col);
        if (target instanceof Key) 
        {
            player.addKey(); maze.removeCell(row,col); return KEY_ACQUIRED;
        }
        if (target instanceof Door && !((Door)target).isOpen()) 
        {
            player.useKey(); ((Door)target).open(); return DOOR_OPENED;
        }
        if (target instanceof Trap) 
        {
            ((Trap)target).hit(player);
            if (player.getHp() == 0) { status = STATUS_GAME_OVER; return GAME_OVER; }
            return TRAP_HIT;
        }
        if (target instanceof Exit) 
        {
            status = stageIndex == STAGES.length-1 ? STATUS_VICTORY : STATUS_STAGE_CLEAR;
            return status == STATUS_VICTORY ? VICTORY : STAGE_CLEAR;
        }
        return MOVED;
    }
}
