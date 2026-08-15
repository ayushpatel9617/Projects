import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int rollNo;
        float marks1, marks2, marks3;
        float total, percentage;

        System.out.println("===== Student Management System =====");

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();

        System.out.print("Enter marks of Subject 1: ");
        marks1 = sc.nextFloat();

        System.out.print("Enter marks of Subject 2: ");
        marks2 = sc.nextFloat();

        System.out.print("Enter marks of Subject 3: ");
        marks3 = sc.nextFloat();

        total = marks1 + marks2 + marks3;
        percentage = total / 3;

        System.out.println("\n===== Student Details =====");
        System.out.println("Name       : " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage : " + percentage + "%");

        if (percentage >= 90) {
            System.out.println("Grade      : A");
        } else if (percentage >= 75) {
            System.out.println("Grade      : B");
        } else if (percentage >= 60) {
            System.out.println("Grade      : C");
        } else if (percentage >= 40) {
            System.out.println("Grade      : D");
        } else {
            System.out.println("Grade      : F");
        }

        sc.close();
    }
}
