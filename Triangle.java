public class Triangle {
    private Point p1;
    private Point p2;
    private Point p3;

    // Constructor validating and utilizing the Point copy constructor
    public Triangle(Point p1, Point p2, Point p3) {
        if (p1 == null || p2 == null || p3 == null) {
            throw new IllegalArgumentException("Triangle vertices cannot be null.");
        }
        this.p1 = new Point(p1);
        this.p2 = new Point(p2);
        this.p3 = new Point(p3);
    }

    @Override
    public String toString() {
        return "Triangle Vertices: A" + p1.toString() + ", B" + p2.toString() + ", C" + p3.toString();
    }
}