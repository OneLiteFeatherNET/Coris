package net.onelitefeather.coris.shape;

import net.minestom.server.coordinate.Point;
import net.onelitefeather.coris.util.Intersect;
import org.jetbrains.annotations.ApiStatus;

/**
 * The shape interface represents the area of a specific room.
 * It can be used to check if a position is inside the area or not.
 * The shape is a 2D or 3D representation of the area.
 *
 * @author theEvilReaper
 * @version 1.4.0
 * @since 0.1.0
 */
@ApiStatus.Experimental
public interface Shape extends Comparable<Shape>, Intersect<Point> {

    /**
     * Returns the minimum point of the shape.
     *
     * @return minimum point
     */
    Point min();

    /**
     * Returns the maximum point of the shape.
     * @return maximum point
     */
    Point max();

    /**
     * Compares two shapes by their minimum point and, if those are equal, by their maximum point.
     * The points are compared lexicographically by x, y and z.
     *
     * @param other the shape to compare with
     * @return a negative value, zero or a positive value if this shape is less than, equal to or greater than the other
     */
    @Override
    default int compareTo(Shape other) {
        int cmpMin = comparePoints(min(), other.min());
        return cmpMin != 0 ? cmpMin : comparePoints(max(), other.max());
    }

    private static int comparePoints(Point first, Point second) {
        int cmpX = Double.compare(first.x(), second.x());
        if (cmpX != 0) return cmpX;

        int cmpY = Double.compare(first.y(), second.y());
        if (cmpY != 0) return cmpY;

        return Double.compare(first.z(), second.z());
    }
}
