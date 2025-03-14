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
}
