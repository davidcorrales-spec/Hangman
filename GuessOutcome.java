package model;

public class GuessOutcome {
    public enum Status {
        HIT,
        MISS,
        ALREADY_GUESSED,
        INVALID_INPUT,
        GAME_ALREADY_FINISHED
    }

    private final Status status;
    private final char letter;
    private final int occurrencesInWord;
    private final int remainingAttempts;
    private final int mistakes;
    private final GameState gameState;

    public GuessOutcome(Status status, char letter, int occurrencesInWord,
                        int remainingAttempts, int mistakes, GameState gameState) {
        this.status = status;
        this.letter = letter;
        this.occurrencesInWord = occurrencesInWord;
        this.remainingAttempts = remainingAttempts;
        this.mistakes = mistakes;
        this.gameState = gameState;
    }

    public Status getStatus() { return status; }
    public char getLetter() { return letter; }
    public int getOccurrencesInWord() { return occurrencesInWord; }
    public int getRemainingAttempts() { return remainingAttempts; }
    public int getMistakes() { return mistakes; }
    public GameState getGameState() { return gameState; }
}