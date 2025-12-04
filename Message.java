import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;

    // Types: WELCOME, STATE, MOVE, INVALID_MOVE, GAME_OVER, TIE,
    // RESTART, COUNTDOWN, OPPONENT_DISCONNECTED, INFO
    public String type;

    // For MOVE: which column
    public int column;

    // For STATE / GAME_OVER / RESTART / TIE: board + whose turn
    public Board board;
    public int currentPlayer;   // whose turn (1 or 2) or winner for GAME_OVER

    // General text message
    public String text;

    // For COUNTDOWN
    public int countdown;

    public Message(String type) {
        this.type = type;
    }
}
