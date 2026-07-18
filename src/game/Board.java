package game;

public class Board
{
    private final int[][] board = new int[3][3];

    /*  ======= *
     *  Getters *
     *  ======= */

    public int[][] getBoard()
    {
        int[][] boardCopy = new int[this.board.length][this.board[0].length];
        for (int i = 0; i < this.board.length; i++)
        {
            boardCopy[i] = this.board[i].clone();
        }
        return boardCopy;
    }

    public boolean isMoveValid(Move mv)
    {
        return this.board[mv.column][mv.row] == 0;
    }

    public void makeMove(Move mv, int Player)
    {
        this.board[mv.column][mv.row] = Player;
    }
}
