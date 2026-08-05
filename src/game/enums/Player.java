package game.enums;

public enum Player
{
    FIRST(1, "O"),
    SECOND(-1, "X"),
    NONE(0, " ");

    public final int value;
    public final String symbol;

    Player(int value, String symbol)
    {
        this.value = value;
        this.symbol = symbol;
    }

    public Player nextPlayer() { return this == FIRST ? SECOND : FIRST; }
}
