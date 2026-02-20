import java.util.Scanner;

public class StudentScoreCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input values
        System.out.println("=== STUDENT FINAL SCORE CALCULATOR ===");
        System.out.print("Enter assignment score (0-100): ");
        double assignment = sc.nextDouble();
        
        System.out.print("Enter quiz score (0-100): ");
        double quiz = sc.nextDouble();
        
        System.out.print("Enter midterm exam score (0-100): ");
        double uts = sc.nextDouble();
        
        System.out.print("Enter final exam score (0-100): ");
        double uas = sc.nextDouble();
        
        // Validate sc range
        if (assignment < 0 || assignment > 100 || quiz < 0 || quiz > 100 ||
            uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            System.out.println("INVALID VALUE");
            return;
        }
        
        // Calculate final score
        double finalScore = (assignment * 0.2) + (quiz * 0.2) + (uts * 0.3) + (uas * 0.3);
        
        // Convert to letter grade and equivalent value
        String letterGrade;
        double equivalentValue;
        String qualification;
        
        if (finalScore >= 80 && finalScore <= 100) {
            letterGrade = "A";
            equivalentValue = 4.0;
            qualification = "Sangat Baik";
        } else if (finalScore >= 73) {
            letterGrade = "B+";
            equivalentValue = 3.5;
            qualification = "Lebih dari Baik";
        } else if (finalScore >= 65) {
            letterGrade = "B";
            equivalentValue = 3.0;
            qualification = "Baik";
        } else if (finalScore >= 60) {
            letterGrade = "C+";
            equivalentValue = 2.5;
            qualification = "Lebih dari Cukup";
        } else if (finalScore >= 50) {
            letterGrade = "C";
            equivalentValue = 2.0;
            qualification = "Cukup";
        } else if (finalScore >= 39) {
            letterGrade = "D";
            equivalentValue = 1.0;
            qualification = "Kurang";
        } else {
            letterGrade = "E";
            equivalentValue = 0.0;
            qualification = "Gagal";
        }
        
        // Determine PASS/NOT PASS
        String status;
        if (letterGrade.equals("A") || letterGrade.equals("B+") || 
            letterGrade.equals("B") || letterGrade.equals("C+") || 
            letterGrade.equals("C")) {
            status = "PASS";
        } else {
            status = "NOT PASS";
        }
        
        // Display results
        System.out.println("\n=== RESULT ===");
        System.out.printf("Final Score: %.2f\n", finalScore);
        System.out.println("Letter Grade: " + letterGrade);
        System.out.println("Equivalent Value: " + equivalentValue);
        System.out.println("Qualification: " + qualification);
        System.out.println("Status: " + status);
    }
}