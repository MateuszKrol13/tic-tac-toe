package game;

import game.enums.GameState;
import game.enums.Player;

public class Game
{
    private final Board gameBoard = new Board();
    private Player currentPlayer = Player.FIRST;

    // score containers
    private int[] col_scores =  new int[3];
    private int[] row_scores = new int[3];
    private int posDiagonal = 0;
    private int negDiagonal = 0;

    // total moves to track the game progress
    private int totalMoves = 0;

    /*  ======= *
    *   Getters *
    *   ======= */

    public Player[][] getGameBoard() { return this.gameBoard.getBoard(); }
    public Player getCurrentPlayer() { return this.currentPlayer; }

    /* ============== *
    *  Public methods *
    *  ============== */

    public boolean makeMove(Move mv)
    {
        if (!this.gameBoard.isMoveValid(mv)) return false;

        this.gameBoard.makeMove(mv, this.currentPlayer);

        // update scores
        col_scores[mv.column] += this.currentPlayer.value;
        row_scores[mv.row] += this.currentPlayer.value;
        /*
        * Absolute difference points to negative diagonal; 0-0 = 0, 1-1 = 0, 2-2 = 0
        * Sum points to positive diagonal; 2+0 = 2, 1+1 = 2, 0+2 = 2
        */
        if (Math.abs(mv.column-mv.row) == 0) negDiagonal += this.currentPlayer.value;
        if (mv.column + mv.row == 2) posDiagonal += this.currentPlayer.value;
        totalMoves += 1;

        // player finished move
        this.currentPlayer = this.currentPlayer.nextPlayer();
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
}
