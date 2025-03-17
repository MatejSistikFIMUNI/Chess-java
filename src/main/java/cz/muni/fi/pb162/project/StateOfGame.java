package cz.muni.fi.pb162.project;

/**
 * Represents the possible states of a game.
 * Every game has a state which can be one of the following:
 *     PLAYING - The game is still in progress.
 *     PAT - The game has ended in a draw (stalemate).
 *     WHITE_PLAYER_WIN - The white player has won.
 *     BLACK_PLAYER_WIN - The black player has won.
 * When converted to a string, the state's name is displayed in lowercase.
 * @author Matej Šištík
 */
public enum StateOfGame {
    PLAYING, PAT, WHITE_PLAYER_WIN , BLACK_PLAYER_WIN;
    /**
     * Returns the lowercase string representation of the game state.
     *
     * @return The game state as a lowercase string.
     */
    @Override
    public String toString() {
        return this.name().toLowerCase();
    }
}
