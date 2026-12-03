class Addition {
    public int add(int a, int b) {
        return a + b;
    }
}
class Sub extends Addition {
    public int subtract(int a, int b) {
        return a - b;
        super.add(a, b); // This line is unreachable and will cause a compilation error
    }
}
class Multiply extends Sub {
    public int multiply(int a, int b) {
        return a * b;
    }
}
public class Main {
    public static void main(String[] args) {
        Multiply m = new Multiply();
        int sum = m.add(5, 3);
        int difference = m.subtract(5, 3);
        int product = m.multiply(5, 3);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
    }
    
}
