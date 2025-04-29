package cz.muni.fi.pb162.project.exceptions;

/**
 * Exception thrown when an invalid or not allowed move is attempted in the game.
 * This exception is used to indicate that a move violates the rules or constraints of the game.
 * It extends the {@link Exception} class.
 * <p>There are three constructors available:</p>
 * <ul>
 *   <li>{@link #NotAllowedMoveException()} - Constructs a new exception with no detail message.</li>
 *   <li>{@link #NotAllowedMoveException(String)} - Constructs a new exception with the specified detail message.</li>
 *   <li>{@link #NotAllowedMoveException(Throwable)} - Constructs a new exception with the specified cause.</li>
 * </ul>
 * @author Matej Šištík
 */
public class NotAllowedMoveException extends Exception {

    /**
     * Constructs a new NotAllowedMoveException with no detail message.
     */
    public NotAllowedMoveException() {
        super();
    }

    /**
     * Constructs a new NotAllowedMoveException with the specified detail message.
     *
     * @param message the detail message
     */
    public NotAllowedMoveException(String message) {
        super(message);
    }

    /**
     * Constructs a new NotAllowedMoveException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public NotAllowedMoveException(Throwable cause) {
        super(cause);
    }
}
