import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] subjects = {"Group 1", "Group 2", "Group 3", "Group 4", "Group 5", "Group 6"};
        int[] grades = new int[6];
        int eePoints, tokPoints;

        // Input Group 1-6 subjects
        System.out.println("Enter your Group 1 (Primary Language) subject:");
        subjects[0] = scanner.nextLine();
        System.out.println("Enter your Group 2 (Second Language) subject:");
        subjects[1] = scanner.nextLine();
        System.out.println("Enter your Group 3 (Humanities) subject:");
        subjects[2] = scanner.nextLine();
        System.out.println("Enter your Group 4 (Sciences) subject:");
        subjects[3] = scanner.nextLine();
        System.out.println("Enter your Group 5 (Math) subject:");
        subjects[4] = scanner.nextLine();
        System.out.println("Enter your Group 6 (Art/Extra Science/Humanities) subject:");
        subjects[5] = scanner.nextLine();

        // Input grades for each subject
        for (int i = 0; i < subjects.length; i++) {
            System.out.println("Enter grade for " + subjects[i] + ":");
            grades[i] = scanner.nextInt();
            grades[i] = Math.min(grades[i], 7); // Ensure max grade is 7
        }

        // Input Extended Essay (EE) and Theory of Knowledge (TOK) points
        System.out.println("Enter Extended Essay (EE) grade:");
        int eeGrade = scanner.nextInt();
        eeGrade = Math.min(eeGrade, 34); // Ensure max grade is 34

        System.out.println("Enter Theory of Knowledge (TOK) grade:");
        int tokGrade = scanner.nextInt();
        tokGrade = Math.min(tokGrade, 10); // Ensure max grade is 10

        // Calculate average grade
        double averageGrade = calculateAverageGrade(grades);

        // Predict overall IB 45 grade
        int predictedGrade = predictIB45Grade(averageGrade, grades, eeGrade, tokGrade);

        // Determine overall grade category for Extended Essay (EE)
        String eeCategory = determineEECategory(eeGrade);

        // Determine overall grade category for Theory of Knowledge (TOK)
        String tokCategory = determineTOKCategory(tokGrade);


        System.out.println("Average Grade: " + averageGrade);
        System.out.println("Predicted IB 45 Grade: " + predictedGrade);
        System.out.println("Extended Essay (EE) Category: " + eeCategory);
        System.out.println("Theory of Knowledge (TOK) Category: " + tokCategory);
    }

    // Method to calculate the average grade
    public static double calculateAverageGrade(int[] grades) {
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.length;
    }

    // Method to predict the IB 45 grade
    public static int predictIB45Grade(double averageGrade, int[] grades, int eeGrade, int tokGrade) {
        int predictedGrade = 45;
        double trend = averageGrade - grades[0]; // Assuming the first grade as the starting point

        // Check for improving or worsening trend
        if (trend > 0) {
            predictedGrade += Math.round(trend);
        } else if (trend < 0) {
            predictedGrade -= Math.round(Math.abs(trend));
        }

        // Adjust grade based on Extended Essay (EE) and Theory of Knowledge (TOK) points
        predictedGrade += eeGrade + tokGrade;

        // Ensure the predicted grade does not exceed 45
        predictedGrade = Math.min(predictedGrade, 45);

        return predictedGrade;
    }

    // Method to determine the Extended Essay (EE) category
    public static String determineEECategory(int eeGrade) {
        if (eeGrade >= 27) {
            return "A";
        } else if (eeGrade >= 21) {
            return "B";
        } else if (eeGrade >= 14) {
            return "C";
        } else if (eeGrade >= 7) {
            return "D";
        } else {
            return "E";
        }
    }

    // Method to determine the Theory of Knowledge (TOK) category
    public static String determineTOKCategory(int tokGrade) {
        if (tokGrade >= 10 || (tokGrade == 9 && tokGrade % 2 == 1)) {
            return "A";
        } else if (tokGrade >= 7) {
            return "B";
        } else if (tokGrade >= 4) {
            return "C";
        } else if (tokGrade >= 2) {
            return "D";
        } else {
            return "E";
        }
    }
}