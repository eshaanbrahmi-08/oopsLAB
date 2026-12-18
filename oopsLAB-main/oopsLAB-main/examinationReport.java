import java.util.Scanner;

enum Result {
    PASS,
    FAIL,
    ABSENT
}

class Student {
    private String usn;
    private String name;
    private Integer marks;     private Result resultStatus;

    // Constructor
    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
       
        this.marks = rawMarks;
       
        this.resultStatus = calculateResult();
    }

    private Result calculateResult() {
        if (this.marks == -1) {
            return Result.ABSENT;
        } else if (this.marks >= 40) {
            return Result.PASS;
        } else {
            return Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Examination Result ---");
        System.out.println("USN           : " + this.usn);
        System.out.println("Name          : " + this.name);
       
        if (this.marks == -1) {
            System.out.println("Marks         : N/A (Absent)");
        } else {
            System.out.println("Marks         : " + this.marks);
        }
       
        System.out.println("Result Status : " + this.resultStatus);
        System.out.println("--------------------------");
    }
}

public class examinationReport {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int inputMarks = scanner.nextInt();

        if (inputMarks < -1 || inputMarks > 100) {
            System.out.println("Invalid marks entered. Please enter a value between 0 and 100, or -1 for Absent.");
        } else {
            Student student = new Student(usn, name, inputMarks);
            student.displayResult();
        }

        scanner.close();
    }
}