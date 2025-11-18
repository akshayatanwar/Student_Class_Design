import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int roll;
    private String name;
    private String course;
    private float marks;
    private char grade;

    public void input(Scanner sc) {
        System.out.print("Enter Roll Number: ");
        roll = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Course: ");
        course = sc.nextLine();

        System.out.print("Enter Marks (0-100): ");
        marks = Float.parseFloat(sc.nextLine());

        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else if (marks >= 40) grade = 'D';
        else grade = 'F';
    }

    public void display() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Roll Number: " + roll);
        System.out.println("Name       : " + name);
        System.out.println("Course     : " + course);
        System.out.println("Marks      : " + marks);
        System.out.println("Grade      : " + grade);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Student Record Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Student s = new Student();
                    s.input(sc);
                    students.add(s);
                    System.out.println("Student Added!");
                    break;

                case 2:
                    if (students.isEmpty())
                        System.out.println("No records found.");
                    else
                        for (Student st : students)
                            st.display();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}