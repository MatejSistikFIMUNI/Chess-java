package cz.muni.fi.pb162.project.exceptions;


/**
 * @author Matej Šištík
 * Exception thrown when a required player is missing in the game.
 * This exception is used to indicate that a player-related operation
 * cannot be completed because the player is not present.
 * It extends the {@link RuntimeException} class.
 * <p>There are three constructors available:</p>
 * <ul>
 *   <li>{@link #MissingPlayerException()} - Constructs a new exception with no detail message.</li>
 *   <li>{@link #MissingPlayerException(String)} - Constructs a new exception with the specified detail message.</li>
 *   <li>{@link #MissingPlayerException(Throwable)} - Constructs a new exception with the specified cause.</li>
 * </ul>
 */
public class MissingPlayerException extends RuntimeException {

    /**
     * Constructs a new MissingPlayerException with no detail message.
     */
    public MissingPlayerException() {
        super();
    }

    /**
     * Constructs a new MissingPlayerException with the specified detail message.
     *
     * @param message the detail message
     */
    public MissingPlayerException(String message) {
        super(message);
    }

    /**
     * Constructs a new MissingPlayerException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public MissingPlayerException(Throwable cause) {
        super(cause);
    }
}

