import java.util.Scanner;

class MarksOutOfBoundException extends Exception {
    MarksOutOfBoundException(String message) {
        super(message);
    }
}

public class StudentMarks {

    
    static void checkMarks(int marks) throws MarksOutOfBoundException {
        if (marks > 100) {
            throw new MarksOutOfBoundException("Marks Out Of Bound! Marks cannot be greater than 100.");
        } else {
            System.out.println("Marks are valid.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        try {
            checkMarks(marks);
            System.out.println("Roll No: " + rollNo + ", Marks: " + marks);
        } catch (MarksOutOfBoundException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}