// Import stuff needed for our unit tests using JUnit
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

// Test class for IntPoint using assertions
public class IntPointTest {

    // Instances of the class used in our tests
    private IntPoint origin;
    private IntPoint ptA;
    private IntPoint ptB;

    // Setup our instances before each test
    @BeforeEach
    public void setUp() {
        origin = new IntPoint();
        ptA = new IntPoint(3, 4);
        ptB= new IntPoint(3, 4);
    }

    // Test that equals works in both directions
    @Test
    public void testEquals() {
        assertTrue(ptA.equals(ptB));
        assertFalse(ptA.equals(origin));
    }

    // Check the components after translation
    @Test
    public void testTranslate() {
        System.out.println(ptA);
        ptA.translate(5, 6);
        assertEquals(ptA.x, 8);
        assertEquals(ptA.y, 10);
    }

    // Check the components after scaling
    @Test
    public void testScale() {
        ptA.scale(2, 2);
        assertEquals(ptA.x, 6);
        assertEquals(ptA.y, 8);
    }

    // Check distances within a tolerance
    @Test
    public void testDistance() {
        assertEquals(ptA.distance(origin), 5.0, 0.00001);
        assertEquals(origin.distance(origin), 0.0, 0.00001);
    }
}