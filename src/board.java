public class board {
    private int[][] grid = new int[3][3];
    private int turn = 1;

    public void place(int[] cell){
        grid[cell[0]][cell[1]]= turn;
    }
    public void setTurn(){
        turn *=-1;
    }
    public int checkWin(){
        return 1
    }

}
