package game;


import java.util.Arrays;

public class Game
{
    private final Board gameBoard = new Board();
    private GameState currentState = GameState.IN_PROGRESS;
    private int currentPlayer = 1;

    // score containers
    int[] col_scores =  new int[3];
    int[] row_scores = new int[3];
    int posDiagonal = 0;
    int negDiagonal = 0;

    // total moves to track the game progress
    int totalMoves = 0;

    /*  ======= *
    *   Getters *
    *   ======= */

    /* ============== *
    *  Public methods *
    *  ============== */

    public boolean makeMove(Move mv)
    {
        if (!this.gameBoard.isMoveValid(mv)) return false;

        this.gameBoard.makeMove(mv, this.currentPlayer);

        // update scores
        col_scores[mv.column] += this.currentPlayer;
        row_scores[mv.row] += this.currentPlayer;
        /*
        * Absolute difference points to negative diagonal; 0-0 = 0, 1-1 = 0, 2-2 = 0
        * Sum points to positive diagonal; 2+0 = 2, 1+1 = 2, 0+2 = 2
        */
        if (Math.abs(mv.column-mv.row) == 0) negDiagonal += this.currentPlayer;
        if (mv.column + mv.row == 2) posDiagonal += this.currentPlayer;
        totalMoves += 1;

        // player finished move
        this.currentPlayer *= -1;
        return true;
    }

    public GameState checkGameState()
    {
        // check columns & rows
        for(int i =0; i < col_scores.length; i++)
        {
            if (col_scores[i] == 3 || row_scores[i] == 3) return GameState.WIN_P1;
            if (col_scores[i] == -3 || row_scores[i] == -3) return GameState.WIN_P2;
        }

        // check diagonals
        if (posDiagonal == 3 || negDiagonal == 3) return GameState.WIN_P1;
        if (posDiagonal == -3 || negDiagonal == -3) return GameState.WIN_P2;

        // check if no more moves
        if (totalMoves < 9) return GameState.IN_PROGRESS;
        else return GameState.TIE;

    }

    public void printGame()
    {

        // Example:
        /*
        -------------
        | X | O | X |
        -------------
        | X |   |   |
        -------------
        | O |   | X |
        -------------

        Player turn: 'X'
        */
        String horizontalSep = "-".repeat(13);

        System.out.println(horizontalSep);
        for (int[] col : gameBoard.getBoard())
        {
            String rowLine = "|";
            for (int row : col)
            {
                String cellChar;
                if (row == 1) cellChar = "O";
                else if (row == -1) cellChar = "X";
                else cellChar = " ";
                rowLine += " " + cellChar + " ";
            }
            System.out.println(rowLine + "|");
            System.out.println(horizontalSep);
        }
        System.out.println("Player turn: " + (currentPlayer == 1 ? "O" : "X" ));
    }
}
