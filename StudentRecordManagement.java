import java.util.Scanner;

class Student {
    private int rollNumber;
    private String studentName;
    private double[] marks;

    Student(int rollNumber, String studentName, double[] marks) {
        this.rollNumber = rollNumber;
        this.studentName = studentName;
        this.marks = marks;
    }

    double calculateTotal() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    double calculateAverage() {
        return calculateTotal() / marks.length;
    }

    String calculateGrade() {
        double average = calculateAverage();

        if (average >= 90) return "A";
        else if (average >= 80) return "B";
        else if (average >= 70) return "C";
        else if (average >= 60) return "D";
        else if (average >= 50) return "E";
        else return "F";
    }

    void displayRecord() {
        System.out.println("\\nRoll Number : " + rollNumber);
        System.out.println("Student Name: " + studentName);
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + " Marks: " + marks[i]);
        }
        System.out.printf("Total Marks : %.2f%n", calculateTotal());
        System.out.printf("Average     : %.2f%n", calculateAverage());
        System.out.println("Grade       : " + calculateGrade());
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjectCount = sc.nextInt();

        if (n <= 0 || subjectCount <= 0) {
            System.out.println("Student and subject counts must be positive.");
            sc.close();
            return;
        }

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\\nEnter student " + (i + 1) + " details");
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Student name: ");
            String name = sc.nextLine();

            double[] marks = new double[subjectCount];
            for (int j = 0; j < subjectCount; j++) {
                System.out.print("Marks for subject " + (j + 1) + " (0-100): ");
                marks[j] = sc.nextDouble();

                while (marks[j] < 0 || marks[j] > 100) {
                    System.out.print("Enter marks between 0 and 100: ");
                    marks[j] = sc.nextDouble();
                }
            }

            students[i] = new Student(roll, name, marks);
        }

        System.out.println("\\n========== STUDENT RECORDS ==========");
        for (Student student : students) {
            student.displayRecord();
        }

        sc.close();
    }
}
