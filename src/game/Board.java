package game;

import game.enums.Player;
import java.util.Arrays;

public class Board
{
    private static final int BOARD_SIZE = 3;
    private final Player[][] board = new Player[BOARD_SIZE][BOARD_SIZE];

    public Board()
    {
        for (Player[] row: board) { Arrays.fill(row, Player.NONE); }
    }

    /*  ======= *
     *  Getters *
     *  ======= */

    public Player[][] getBoard()
    {
        Player[][] boardCopy = new Player[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++)
        {
            boardCopy[i] = Arrays.copyOf(board[i], board[i].length);
        }
        return boardCopy;
    }

    /*  ============== *
     *  Public Methods *
     *  ============== */

    public boolean isMoveValid(Move mv)
    {
        if (mv.column < 0 || mv.column >= BOARD_SIZE) { return false; }
        if (mv.row < 0 || mv.row >= BOARD_SIZE) { return false; }

        return this.board[mv.row][mv.column] == Player.NONE;
    }

    public void makeMove(Move mv, Player player)
    {
        this.board[mv.row][mv.column] = player;
    }
}
