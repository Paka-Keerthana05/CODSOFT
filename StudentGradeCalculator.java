
import java.util.Scanner;

public class StudentGradeCalculator {

    public static void GradeCalculator(Scanner sc) {
        System.out.print("Enter number of Subjects:");
        int subjects = sc.nextInt();
        float TotalMarks = 0;
        System.out.println("Enter marks for " + subjects + " subjects (out of 100 each):");
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter " + (i + 1) + " Subject Marks ->");
            float Marks = sc.nextFloat();
            TotalMarks += Marks;
        }
        float Avgper = ((TotalMarks) / (subjects * 100)) * 100;
        StringBuilder grade = new StringBuilder();
        if (Avgper < 40) {
            grade.append("F");
        } else {
            if (Avgper >= 90) {
                grade.append("O");
            } else if (Avgper >= 80 && Avgper < 90) {
                grade.append("A+");
            } else if (Avgper >= 70 && Avgper < 80) {
                grade.append("A");
            } else if (Avgper >= 60 && Avgper < 70) {
                grade.append("B+");
            } else if (Avgper >= 50 && Avgper < 60) {
                grade.append("B");
            } else {
                grade.append("C");
            }
        }
        System.out.println("\n--- Result ---");
        System.out.println("Total Marks Achieved " + TotalMarks);
        System.out.println("Average percentage " + Avgper);
        System.out.println("Grade : " + grade.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeCalculator(sc);
    }
}
