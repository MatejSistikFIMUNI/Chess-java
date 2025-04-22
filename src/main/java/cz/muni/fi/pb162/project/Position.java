package cz.muni.fi.pb162.project;

/**
 * @author Matej Šištík
 * Represents a position that captures and converges two types of value pairs
 * A position can be represented in two ways:
 *  As a combination of a letter and a number (e.g., "a1", "b6")
 *  The letter represents the column and the number represents the line
 *  As indices from 0 for both column and line
 *  @param column The column index (0-based).
 *  @param line   The line index (0-based).
 */
public record Position(int column, int line) implements Comparable<Position>{
    /**
     * constant containing ascii value of 'a'
     */
    private static final int VALUE_OF_A = 97;
    /**
     * Overloaded constructor that takes the column as a letter and line as an integer
     * which are converted into real two-dimensional positions in array
     * @param column char starting from 'a'
     * @param line integer starting from 1
     */
    public Position(char column, int line) {
        this(column - VALUE_OF_A, line - 1);
    }

    /**
     * Returns a new position by adding the column and line values of the given position
     * to the current position.
     * @param position The position whose column and line values will be added to this position.
     * @return A new position representing the summed coordinates.
     */
    public Position add(Position position) {
        return new Position(column + position.column(), line + position.line());
    }

    /**
     * Compares this position with another position for order.
     * Positions are compared first by their column values, and if those are equal,
     * by their line values.
     *
     * @param other the position to be compared with this position
     * @return a negative integer, zero, or a positive integer as this position
     *         is less than, equal to, or greater than the specified position
     */
    @Override
    public int compareTo(Position other) {
        int lineComparison = Integer.compare(this.line(), other.line());
        return lineComparison != 0 ? lineComparison : Integer.compare(this.column(), other.column());
    }

    /**
     * method that converts positions into human-readable format
     * char starting from character a representing column
     * number starting from 1 representing line
     * @return human-readable format of position
     */

    @Override
    public String toString() {
        return (char)(column + VALUE_OF_A) + String.valueOf(line + 1);
    }

}
