import java.util.Scanner;

public class Rectangle_Area{

    int length;
    int breadth;

    void findArea() {

        int area = length * breadth; // local variable

        System.out.println("Length = " + length);
        System.out.println("Breadth = " + breadth);
        System.out.println("Area = " + area);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Rectangle_Area rectangle = new Rectangle_Area();

        System.out.println("Enter Length:");
        rectangle.length = scanner.nextInt();

        System.out.println("Enter Breadth:");
        rectangle.breadth = scanner.nextInt();

        rectangle.findArea();

        scanner.close();
    }
}