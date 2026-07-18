import game.Game;
import game.GameState;
import game.Move;
import ui.ConsoleRenderer;


public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to Tic-Tac-Toe! Running new game...");

        final Game ticTacToe = new Game();
        final ConsoleRenderer console = new ConsoleRenderer();

        ticTacToe.printGame();

        GameState gameState = GameState.IN_PROGRESS;
        while (gameState == GameState.IN_PROGRESS)
        {
            // make move and validate it
            while (!ticTacToe.makeMove(console.pickMove())) { console.invalidMoveMessage(); }

            // print board state after move
            ticTacToe.printGame();

            // check if game finished -> update game state
            gameState = ticTacToe.checkGameState();
        }

        console.printGameState(gameState);
    }
}