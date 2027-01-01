package net.onelitefeather.coris.shape.intersect;

import net.minestom.server.coordinate.BlockVec;
import net.minestom.server.coordinate.Point;
import net.minestom.server.coordinate.Pos;
import net.minestom.server.coordinate.Vec;
import net.onelitefeather.coris.shape.PointShape;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PointShapeIntersectTest {

    private static final PointShape SHAPE =
            new PointShape(new Vec(2, 2, 2));

    static Stream<Arguments> intersectProvider() {
        return Stream.of(
                Arguments.of(new Vec(2, 2, 2), true, "Exact match"),
                Arguments.of(new Vec(3, 2, 2), false, "X mismatch"),
                Arguments.of(new Vec(2, 3, 2), false, "Y mismatch"),
                Arguments.of(new Vec(2, 2, 3), false, "Z mismatch"),
                Arguments.of(new Pos(2, 2, 2, 90, 45), true, "Pos with view at the same coordinates"),
                Arguments.of(new BlockVec(2, 2, 2), true, "BlockVec at the same coordinates"),
                Arguments.of(new Pos(2.5, 2, 2.5), true, "Pos inside the same block"),
                Arguments.of(new Pos(1.9, 2, 2), false, "Pos in the neighbouring block")
        );
    }

    @ParameterizedTest(name = "{2}")
    @MethodSource("intersectProvider")
    void testIntersect(Point position, boolean expected, String description) {
        assertEquals(expected, SHAPE.intersect(position));
    }
}
