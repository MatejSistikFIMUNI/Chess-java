package cz.muni.fi.pb162.project;

/**
 * Represents an entity that can be moved from one position to another.
 * @author Matej Šištík
 */
public interface Playable {
    /**
     * method moves the piece from the old position to the
     * new position on the board. If there is no piece at the source position or the positions are wrong, then the
     * method does nothing
     * @param oldPosition old position from which piece may be moved
     * @param newPosition new position where piece may be moved
     */
    void move(Position oldPosition, Position newPosition);
/**
 * Starts and runs the game loop until the game ends.
 * This method continuously loops, determining the next player, obtaining user input,
 * increasing the round count, making a move, and updating the game status.
 * The user provides input in the form of two board positions:
 * - The first position represents the piece to be moved.
 * - The second position represents the destination.
 *
 */
    void play();
}
