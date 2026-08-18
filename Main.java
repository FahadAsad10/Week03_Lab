public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("--- Point Practice ---");
            Point p1 = new Point(4, 5);
            Point p2 = new Point(2, 3);
            
            // Testing Copy Constructor
            Point p3 = new Point(p1);
            System.out.println("Copied Point p3: " + p3.toString());

            // Testing Addition & Subtraction
            Point sum = p1.add(p2);
            Point difference = p1.subtract(p2);
            System.out.println("Addition (p1 + p2): " + sum.toString());
            System.out.println("Subtraction (p1 - p2): " + difference.toString());

            System.out.println("\n--- Triangle Practice ---");
            Triangle myTriangle = new Triangle(p1, p2, sum);
            System.out.println(myTriangle.toString());

            System.out.println("\n--- Complex Number Practice ---");
            ComplexNumber c1 = new ComplexNumber(3.5, 2.0);
            ComplexNumber c2 = new ComplexNumber(1.5, -4.0);
            ComplexNumber cSum = c1.add(c2);
            System.out.println("Complex Number 1: " + c1.toString());
            System.out.println("Complex Number Sum: " + cSum.toString());

            // Testing Validation (This will trigger the catch block)
            System.out.println("\n--- Testing Constructor Validation ---");
            Triangle invalidTriangle = new Triangle(p1, null, p3);

        } catch (IllegalArgumentException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }
    }
}