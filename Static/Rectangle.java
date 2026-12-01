import java.util.Scanner;
class Rectangle {

    static Scanner sc = new Scanner(System.in);

    static int l, b;

    static {
        System.out.println("Enter the length:");
        l = sc.nextInt();

        System.out.println("Enter the breadth:");
        b = sc.nextInt();
    }

    public static void main(String[] args) {

        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }

    public static int area() {
        return l * b;
    }

    public static int perimeter() {
        return 2 * (l + b);
    }
}