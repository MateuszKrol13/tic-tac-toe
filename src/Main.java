import game.Game;
import game.enums.GameState;
import ui.ConsoleRenderer;


public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to Tic-Tac-Toe! Running new game...");

        final Game ticTacToe = new Game();
        final ConsoleRenderer console = new ConsoleRenderer();

        console.printGame(ticTacToe.getGameBoard());
        console.printPlayerTurn(ticTacToe.getCurrentPlayer());

        GameState gameState = GameState.IN_PROGRESS;
        while (gameState == GameState.IN_PROGRESS)
        {
            // make move and validate it
            while (!ticTacToe.makeMove(console.pickMove())) { console.invalidMoveMessage(); }

            // print board state after move
            console.printGame(ticTacToe.getGameBoard());
            console.printPlayerTurn(ticTacToe.getCurrentPlayer());

            // check if game finished -> update game state
            gameState = ticTacToe.checkGameState();
        }

        console.printGameState(gameState);
    }
}