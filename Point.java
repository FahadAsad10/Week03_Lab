public class Point {
    private int x;
    private int y;

    // Parameterized constructor
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Copy constructor (Instruction 2)
    public Point(Point other) {
        if (other == null) {
            throw new IllegalArgumentException("Source point cannot be null.");
        }
        this.x = other.x;
        this.y = other.y;
    }

    // Addition of points (Instruction 2)
    public Point add(Point other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot add a null point.");
        }
        return new Point(this.x + other.x, this.y + other.y);
    }

    // Subtraction of points (Instruction 2)
    public Point subtract(Point other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot subtract a null point.");
        }
        return new Point(this.x - other.x, this.y - other.y);
    }

    // toString method (Instruction 2)
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // Getters
    public int getX() { return x; }
    public int getY() { return y; }
}