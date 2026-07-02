package codealpha;

import java.util.ArrayList;

public class Student {

    private String name;
    private ArrayList<Integer> marks;

    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public void addMark(int mark) {
        marks.add(mark);
    }

    public double calculateAverage() {

        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return (double) sum / marks.size();
    }

    public int getHighestMark() {

        int max = marks.get(0);

        for (int mark : marks) {

            if (mark > max) {
                max = mark;
            }
        }

        return max;
    }

    public int getLowestMark() {

        int min = marks.get(0);

        for (int mark : marks) {

            if (mark < min) {
                min = mark;
            }
        }

        return min;
    }

    public void displayReport() {

        System.out.println("\n===== STUDENT REPORT =====");

        System.out.println("Name     : " + name);
        System.out.println("Marks    : " + marks);
        System.out.println("Average  : " + calculateAverage());
        System.out.println("Highest  : " + getHighestMark());
        System.out.println("Lowest   : " + getLowestMark());
    }
}
