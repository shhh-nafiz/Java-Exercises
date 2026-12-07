import java.util.Scanner;

public class CgpaCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int students = 5;
        int subjects = 5;

        double[][] gradePoints = new double[students][subjects];

        double[] credits = new double[subjects];

        System.out.println("Enter credits for 5 subjects:");

        for (int j = 0; j < subjects; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            credits[j] = sc.nextDouble();
        }
        for (int i = 0; i < students; i++) {

            System.out.println("\nEnter grade points for Student " + (i + 1));

            for (int j = 0; j < subjects; j++) {

                System.out.print("Subject " + (j + 1) + ": ");
                gradePoints[i][j] = sc.nextDouble();

            }
        }
        for (int i = 0; i < students; i++) {

            double totalPoints = 0;
            double totalCredits = 0;

            for (int j = 0; j < subjects; j++) {

                totalPoints += gradePoints[i][j] * credits[j];

                totalCredits += credits[j];

            }

            double cgpa = totalPoints / totalCredits;

            System.out.println("\nCGPA of Student " + (i + 1) + ": " + cgpa);
        }


    }
}
