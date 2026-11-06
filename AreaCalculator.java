//create class with overloaded area methods to calculate area of square 
import java.util.Scanner;

class AreaCalculator {

    // Area of Square
    double area(double side) {
        return side * side;
    }

    // Area of Rectangle
    double area(double length, double breadth) {
        return length * breadth;
    }

    // Area of Circle
    double area(float radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AreaCalculator obj = new AreaCalculator();

        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();

        System.out.print("Enter radius of circle: ");
        float radius = sc.nextFloat();

        System.out.println("\nArea of Square: " + obj.area(side));

        System.out.println("Area of Rectangle: " + obj.area(length, breadth));

        System.out.println("Area of Circle: " + obj.area(radius));

        sc.close();
    }
}
