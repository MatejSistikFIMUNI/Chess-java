package cz.muni.fi.pb162.project.exceptions;

/**
 * @author Matej Šištík
 * Exception thrown when the input format is invalid.
 * This exception is used to indicate that the input does not conform to the expected format.
 * It extends the {@link RuntimeException} class.
 * {@link #InvalidFormatOfInputException()} - Constructs a new exception with no detail message.
 * {@link #InvalidFormatOfInputException(String)} - Constructs a new exception with the specified detail message.
 * {@link #InvalidFormatOfInputException(Throwable)} - Constructs a new exception with the specified cause.
 */
public class InvalidFormatOfInputException extends RuntimeException {

    /**
     * Constructs a new InvalidFormatOfInputException with no detail message.
     */
    public InvalidFormatOfInputException() {
        super();
    }

    /**
     * Constructs a new InvalidFormatOfInputException with the specified detail message.
     *
     * @param message the detail message
     */
    public InvalidFormatOfInputException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidFormatOfInputException with the specified cause.
     *
     * @param cause the cause of the exception
     */
    public InvalidFormatOfInputException(Throwable cause) {
        super(cause);
    }
}