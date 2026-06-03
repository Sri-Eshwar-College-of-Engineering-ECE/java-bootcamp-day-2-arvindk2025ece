import java.util.Scanner;

public class Circle_Area {

    int radius; // instance variable

    void calculateArea() {

        double pi = 3.14; // local variable
        double area = pi * radius * radius;

        System.out.println("Radius = " + radius);
        System.out.println("Area = " + area);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Circle_Area circle = new Circle_Area();

        System.out.println("Enter Radius:");
        circle.radius = scanner.nextInt();

        circle.calculateArea();

        scanner.close();
    }
}