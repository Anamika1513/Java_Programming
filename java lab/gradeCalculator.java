import java.util.Scanner;

public class gradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your percentage: ");
        int percentage = sc.nextInt();

        // Convert percentage to grade category (0–10)
        int gradeCategory = percentage / 10;

        String grade;

        switch (gradeCategory) {
            case 10:
            case 9:
                grade = "A (Excellent)";
                break;

            case 8:
                grade = "B (Very Good)";
                break;

            case 7:
                grade = "C (Good)";
                break;

            case 6:
                grade = "D (Average)";
                break;

            case 5:
                grade = "E (Below Average)";
                break;

            default:
                grade = "F (Fail)";
                break;
        }

        System.out.println("Your grade is: " + grade);

        sc.close();
    }
}
