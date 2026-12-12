import java.util.Scanner;

// Enumeration representing possible examination results
enum Result {
    PASS,
    FAIL,
    ABSENT
}

class Student {
    private Integer usn;
    private String name;
    private Integer marks; // Wrapper class used instead of primitive int
    private Result resultStatus;

    // Method to accept student details from the user
    public void accept(Scanner scanner) {
        System.out.print("Enter Student Name: ");
        this.name = scanner.nextLine();


        System.out.print("Enter Student USN: ");
        this.usn = scanner.nextInt();

        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int rawMarks = scanner.nextInt(); // Stored initially as primitive int

        // AUTOBOXING: Primitive 'int' is automatically converted to 'Integer' wrapper object
        this.marks = rawMarks;
    }

    // Method to calculate result status and display details
    public void display() {
        // UNBOXING: 'Integer' wrapper object is automatically unboxed to primitive 'int' for comparisons
        if (this.marks == -1) {
            this.resultStatus = Result.ABSENT;
        } else if (this.marks >= 40) {
            this.resultStatus = Result.PASS;
        } else {
            this.resultStatus = Result.FAIL;
        }

        System.out.println("\n--- Examination Result ---");
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);

        if (marks == -1) {
            System.out.println("Marks         : N/A (Absent)");
        } else {
            // UNBOXING: 'marks' is unboxed to perform arithmetic calculation
            double percentage = (marks / 100.0) * 100;
            System.out.println("Marks         : " + marks + " / 100");
            System.out.println("Percentage    : " + percentage + "%");
        }

        System.out.println("Result Status : " + resultStatus);
        System.out.println("--------------------------");
    }
}

public class ExamResultSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student student = new Student();
        student.accept(scanner);
        student.display();

        scanner.close();
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
