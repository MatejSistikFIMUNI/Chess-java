package cz.muni.fi.pb162.project;

import java.util.Comparator;

/**
 * @author Matej Šištík
 * A comparator for `Position` objects that sorts them in reverse order
 * (i.e., descending order based on their natural ordering).
 */
public class PositionInverseComparator implements Comparator<Position> {
    /**
     * Compares two `Position` objects in reverse order.
     *
     * @param o1 the first `Position` object to compare
     * @param o2 the second `Position` object to compare
     * @return a negative integer, zero, or a positive integer as the second
     *         `Position` is less than, equal to, or greater than the first
     */
    @Override
    public int compare(Position o1, Position o2) {
        return o2.compareTo(o1);
    }
}

