import game.Game;
import game.GameState;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to Tic-Tac-Toe! Running new game...");

        final Game ticTacToe = new Game();
        final Scanner s = new Scanner(System.in);
        ticTacToe.printGame();

        GameState gameState = GameState.IN_PROGRESS;
        while (gameState == GameState.IN_PROGRESS)
        {

            try
            {
                System.out.println("Provide column: ");
                int column = s.nextInt();

                System.out.println("Provide row");
                int row = s.nextInt();

                ticTacToe.makeMove(row, column);
            }
            catch (RuntimeException e)
            {
                System.out.println("Wrong cell chosen...");
            }

            // update game state
            System.out.println();
            ticTacToe.printGame();
            gameState = ticTacToe.checkGameState();
        }

        System.out.println("Game ended: " + gameState.toString());
    }
}