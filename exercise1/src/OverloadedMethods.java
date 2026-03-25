public class OverloadedMethods {

    public static void main(String[] args) {
        // Call the method to calculate the area of a rectangle
        double rectangleArea = calculateArea(5.0, 10.0);
        System.out.println("Area of the rectangle: " + rectangleArea);

        // Call the method to calculate the area of a circle
        double circleArea = calculateArea(7.0);
        System.out.println("Area of the circle: " + circleArea);

        // Call the method to calculate the area of a triangle
        double triangleArea = calculateArea(8.0, 12.0, true);
        System.out.println("Area of the triangle: " + triangleArea);
    }

    // Method to calculate the area of a rectangle
    public static double calculateArea(double length, double width) {
        return length * width;
    }

    // Method to calculate the area of a circle
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    // Method to calculate the area of a triangle
    public static double calculateArea(double base, double height, boolean isTriangle) {
        if (isTriangle) {
            return 0.5 * base * height;
        } else {
            return base * height; // not a triangle, can be used for parallelogram or other shapes
        }
    }
}
