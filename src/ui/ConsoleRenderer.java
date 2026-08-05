package ui;

import game.enums.GameState;
import game.enums.Player;
import game.Move;
import game.Board;
import java.util.Scanner;

public class ConsoleRenderer
{
    private final Scanner s = new Scanner(System.in);

    public Move pickMove()
    {
        System.out.println("Provide row: ");
        int row = s.nextInt();

        System.out.println("Provide column");
        int column = s.nextInt();

        return new Move(row, column);
    }

    public void printGame(Player[][] board)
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
        for (Player[] col : board)
        {
            String rowLine = "|";
            for (Player row : col)
            {
                rowLine += " " + row.symbol + " ";
            }
            System.out.println(rowLine + "|");
            System.out.println(horizontalSep);
        }
    }

    public void printPlayerTurn(Player player)
    {
        System.out.println("Player turn: " + player.symbol);
    }

    public void invalidMoveMessage()
    {
        System.out.println("Chosen move is invalid! please make another move...");
    }

    public void printGameState(GameState gs)
    {
        System.out.println("Game ended: " + gs.toString());
    }
}
