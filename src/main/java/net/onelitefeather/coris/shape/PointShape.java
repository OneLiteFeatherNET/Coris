package net.onelitefeather.coris.shape;

import net.minestom.server.coordinate.Point;
import net.minestom.server.coordinate.Vec;

/**
 * The {@link PointShape} represents an implementation of the {@link Shape} interface which describes a single point in a 3D space.
 * It is used to represent a point in the world and can be used to check if a point intersects with the shape.
 *
 * @param position the position of the point in the 3D space
 * @author theEvilReaper
 * @version 1.5.0
 * @since 0.1.0
 */
public record PointShape(Vec position) implements Shape {

    /**
     * {@inheritDoc}
     */
    @Override
    public int compareTo(Shape o) {
        if (!(o instanceof PointShape(Vec position1))) return -1;
        int cmpX = Double.compare(this.position.x(), position1.x());
        if (cmpX != 0) return cmpX;
        int cmpY = Double.compare(this.position.y(), position1.y());
        if (cmpY != 0) return cmpY;
        return Double.compare(this.position.z(), position1.z());
    }

    /**
     * Checks if the given point is located in the same block as this shape.
     *
     * @param position the position to check
     * @return true if both points share the same block coordinates, false otherwise
     */
    @Override
    public boolean intersect(Point position) {
        return this.position.sameBlock(position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point min() {
        return this.max();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Point max() {
        return this.position;
    }
}
