import java.util.Scanner;

public class Student {

    String name;
    int rollNo;

    void display() {

        String college = "ABC Engineering College";

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + college);
    }
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Student student = new Student();

        System.out.println("Enter Name:");
        student.name = input.nextLine();

        System.out.println("Enter Roll No:");
        student.rollNo = input.nextInt();

        student.display();

    }
}