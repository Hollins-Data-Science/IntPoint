// Example of a class that holds an integer point

public class IntPoint {
    // Instance Variables (fields)
    public int x = 0;
    public int y = 0;

    // Full Constructor
    public IntPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Origin Constructor
    public IntPoint() {
    }

    // Static Methods

    // Treat this point as a vector from the orign and return its length
    public static double vectorLength(int x, int y) {
        return Math.sqrt(x * x + y * y);
    }

    // Instance Methods

    // Shift the point in space
    public void translate(int xShift, int yShift) {
        x += xShift;
        y += yShift;
    }

    // Scale the point by factors in each dimension
    public void scale(int xScale, int yScale) {
        x *= xScale;
        y *= yScale;
    }

    // Is this point equal to another point
    public boolean equals(IntPoint other) {
        return ((x == other.x) && (y == other.y));
    }

    // Distance between this point and another point
    public double distance(IntPoint other) {
        return vectorLength(x - other.x, y - other.y);
    }

    // String conversion
    public String toString() {
        return String.format("(%d, %d)", x, y);
    }
}