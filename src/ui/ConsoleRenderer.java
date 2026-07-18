package ui;

import game.GameState;
import game.Move;
import java.util.Scanner;

public class ConsoleRenderer
{
    private final Scanner s = new Scanner(System.in);

    public Move pickMove()
    {
        System.out.println("Provide row: ");
        int column = s.nextInt();

        System.out.println("Provide column");
        int row = s.nextInt();

        return new Move(row, column);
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
