public class Board {
    private int[][] grid = new int[3][3];
    private int turn = 1;

    public Board() {
        reset();
    }

    public void reset() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                grid[i][j] = 0;
        turn = 1;
    }

    public int getCurrentPlayer() {
        return turn;
    }

    public boolean isValidMove(int[] cell) {
        return grid[cell[0]][cell[1]] == 0;
    }

    public String display() {
        StringBuilder sb = new StringBuilder();
        for (int[] row : grid) {
            for (int cell : row) {
                sb.append(cell == 0 ? "." : (cell == 1 ? "X" : "O")).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public void place(int[] cell){
        grid[cell[0]][cell[1]]= turn;
    }
    public void setTurn(){
        turn *=-1;
    }
    public int checkWin(){
        return 1;
    }

}
