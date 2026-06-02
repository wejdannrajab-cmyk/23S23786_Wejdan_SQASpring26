import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Job Market Trends Analysis System ===");
        System.out.print("Enter Job Title: ");
        String jobTitle = scanner.nextLine();

        System.out.print("Enter Sector Code (1=IT, 2=Healthcare, 3=Finance, 4=Education, 5=Engineering): ");
        int sectorCode = scanner.nextInt();

        System.out.print("Enter Monthly Salary (OMR): ");
        double salary = scanner.nextDouble();

        System.out.print("Enter Years of Experience: ");
        int experience = scanner.nextInt();

        // Switch Statement - Sector Classification
        String sector;
        switch (sectorCode) {
            case 1:
                sector = "IT";
                break;
            case 2:
                sector = "Healthcare";
                break;
            case 3:
                sector = "Finance";
                break;
            case 4:
                sector = "Education";
                break;
            case 5:
                sector = "Engineering";
                break;
            default:
                sector = "Unknown";
        }

        // If-Else Statement - Salary Categorization
        String salaryRange;
        String recommendation;

        if (salary < 500) {
            salaryRange = "Low";
            recommendation = "Consider upskilling to increase salary potential";
        } else if (salary >= 500 && salary < 1500) {
            salaryRange = "Medium";
            recommendation = "Good salary range, focus on experience growth";
        } else {
            salaryRange = "High";
            recommendation = "Excellent salary range, maintain skill development";
        }

        // Experience Check
        String expLevel;
        if (experience < 2) {
            expLevel = "Entry Level";
        } else if (experience >= 2 && experience < 5) {
            expLevel = "Mid Level";
        } else {
            expLevel = "Senior Level";
        }

        // Output Results
        System.out.println("\n=== Analysis Result ===");
        System.out.println("Job Title     : " + jobTitle);
        System.out.println("Sector        : " + sector);
        System.out.println("Salary Range  : " + salaryRange + " (" + salary + " OMR)");
        System.out.println("Experience    : " + expLevel + " (" + experience + " years)");
        System.out.println("Recommendation: " + recommendation);

        scanner.close();
    }
}
