package codealpha;

import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(name);

        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();

        for (int i = 1; i <= subjects; i++) {

            System.out.print("Enter Marks of Subject " + i + ": ");

            int marks = sc.nextInt();

            student.addMark(marks);
        }

        student.displayReport();

        sc.close();
    }
}