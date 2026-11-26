package model;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class HangmanGame {
    public static final int MAX_MISTAKES = 6;

    private final String playerName;
    private final String secretWord;
    private final char[] revealedLetters;
    private final Set<Character> guessedLetters;
    private int mistakes;
    private GameState state;
    private boolean historyRecorded;

    public HangmanGame(String playerName, String secretWord) {
        this.playerName = playerName.trim();
        this.secretWord = secretWord.trim().toLowerCase();
        this.revealedLetters = new char[this.secretWord.length()];
        Arrays.fill(this.revealedLetters, '_');
        this.guessedLetters = new LinkedHashSet<>();
        this.mistakes = 0;
        this.state = GameState.IN_PROGRESS;
        this.historyRecorded = false;
    }

    public static boolean isValidPlayerName(String name) {
        return name != null && !name.trim().isEmpty() && !name.contains(",");
    }

    public GuessOutcome guessLetter(char rawChar) {
        if (state == GameState.WON || state == GameState.LOST || state == GameState.NOT_STARTED) {
            return new GuessOutcome(
                GuessOutcome.Status.GAME_ALREADY_FINISHED,
                rawChar, 0, getRemainingAttempts(), mistakes, state
            );
        }

        char letter = Character.toLowerCase(rawChar);
        if (letter < 'a' || letter > 'z') {
            return new GuessOutcome(
                GuessOutcome.Status.INVALID_INPUT,
                rawChar, 0, getRemainingAttempts(), mistakes, state
            );
        }

        if (guessedLetters.contains(letter)) {
            return new GuessOutcome(
                GuessOutcome.Status.ALREADY_GUESSED,
                letter, 0, getRemainingAttempts(), mistakes, state
            );
        }

        guessedLetters.add(letter);

        int count = 0;
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == letter) {
                revealedLetters[i] = letter;
                count++;
            }
        }

        if (count > 0) {
            if (isWordCompletelyRevealed()) {
                state = GameState.WON;
            }
            return new GuessOutcome(
                GuessOutcome.Status.HIT,
                letter, count, getRemainingAttempts(), mistakes, state
            );
        } else {
            mistakes++;
            if (mistakes >= MAX_MISTAKES) {
                mistakes = MAX_MISTAKES;
                state = GameState.LOST;
            }
            return new GuessOutcome(
                GuessOutcome.Status.MISS,
                letter, 0, getRemainingAttempts(), mistakes, state
            );
        }
    }

    public void revealFullWord() {
        for (int i = 0; i < secretWord.length(); i++) {
            revealedLetters[i] = secretWord.charAt(i);
        }
    }

    public boolean isWordCompletelyRevealed() {
        for (char c : revealedLetters) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean shouldRecordHistory() {
        return (state == GameState.WON || state == GameState.LOST) && !historyRecorded;
    }

    public void markHistoryRecorded() {
        this.historyRecorded = true;
    }

    public String getResultLabel() {
        return state == GameState.WON ? "Victoria" : "Derrota";
    }

    public String getPlayerName() { return playerName; }
    public String getSecretWord() { return secretWord; }
    public char[] getRevealedLetters() { return Arrays.copyOf(revealedLetters, revealedLetters.length); }
    public int getMistakes() { return mistakes; }
    public int getRemainingAttempts() { return MAX_MISTAKES - mistakes; }
    public GameState getState() { return state; }
}