import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int rollNumber;
    private double totalMarks;

    public Student(String name, int rollNumber, double totalMarks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.totalMarks = totalMarks;
    }

    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public double getTotalMarks() {
        return totalMarks;
    }
}

public class ManageStudentGrade {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("How many students you want to add? ");
        int studentLength = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < studentLength; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Roll Number: ");
            int rollNumber = sc.nextInt();

            double total = 0;
            System.out.println("Enter marks of 8 subjects:");

            for (int j = 1; j <= 8; j++) {
                System.out.print("Subject " + j + ": ");
                total += sc.nextInt();
            }
            sc.nextLine();

            students.add(new Student(name, rollNumber, total));
        }

        double highest = students.get(0).getTotalMarks();
        double lowest = students.get(0).getTotalMarks();
        double sum = 0;

        for (Student s : students) {
            double marks = s.getTotalMarks();
            sum += marks;

            if (marks > highest)
                highest = marks;

            if (marks < lowest)
                lowest = marks;
        }

        double average = sum / students.size();

        System.out.println("\n===== Student Summary Report =====");
        System.out.println("Name\t\tTotal Marks\tStatus");
        System.out.println("----------------------------------");

        for (Student s : students) {
            String status = (s.getTotalMarks() < 333) ? "Fail" : "Pass";
            System.out.println(
                s.getName() + "\t\t" + s.getTotalMarks() + "\t\t" + status
            );
        }

        System.out.println("----------------------------------");
        System.out.println("Class Average: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks : " + lowest);

        sc.close();
    }
}
