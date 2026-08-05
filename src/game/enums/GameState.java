package game.enums;

public enum GameState {
    WIN_P1("Player 1 Won!"),
    WIN_P2("Player 2 Won!"),
    TIE("Tie :( no winners"),
    IN_PROGRESS("");
    private final String stateMessage;

    GameState(String msg) { this.stateMessage = msg; }

    @Override
    public String toString() { return this.stateMessage; }
}
