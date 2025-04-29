package cz.muni.fi.pb162.project.exceptions;

/**
 * Exception thrown when attempting to access or move a piece on an empty square.
 * @author Matej Šištík
 */
public class EmptySquareException extends Exception {

    /**
     * Constructs a new EmptySquareException with no detail message.
     */
    public EmptySquareException() {
        super();
    }

    /**
     * Constructs a new EmptySquareException with the specified detail message.
     *
     * @param message the detail message
     */
    public EmptySquareException(String message) {
        super(message);
    }
    /**
     * Constructs a new EmptySquareException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public EmptySquareException(Throwable cause) {
        super(cause);
    }
}