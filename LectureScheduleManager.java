import java.util.Scanner;

public class LectureScheduleManager {
    static Scanner input = new Scanner(System.in);
    static String[][] schedule;
    static int numSchedules;
    
    // Function to input lecture schedule data
    public static void inputSchedule() {
        System.out.print("How many lecture schedules? ");
        numSchedules = input.nextInt();
        input.nextLine(); // consume newline
        
        schedule = new String[numSchedules][4];
        
        for (int i = 0; i < numSchedules; i++) {
            System.out.println("\nSchedule " + (i + 1) + ":");
            System.out.print("Course Name: ");
            schedule[i][0] = input.nextLine();
            
            System.out.print("Room: ");
            schedule[i][1] = input.nextLine();
            
            System.out.print("Lecture Day: ");
            schedule[i][2] = input.nextLine();
            
            System.out.print("Lecture Hours: ");
            schedule[i][3] = input.nextLine();
        }
    }
    
    // Function to display all schedules in table form
    public static void displayAllSchedules() {
        if (schedule == null || numSchedules == 0) {
            System.out.println("No schedule data available.");
            return;
        }
        
        System.out.println("\n=== ALL LECTURE SCHEDULES ===");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("| %-3s | %-20s | %-15s | %-10s | %-12s |\n", 
                          "No", "Course Name", "Room", "Day", "Hours");
        System.out.println("-----------------------------------------------------------------");
        
        for (int i = 0; i < numSchedules; i++) {
            System.out.printf("| %-3d | %-20s | %-15s | %-10s | %-12s |\n",
                (i + 1), schedule[i][0], schedule[i][1], 
                schedule[i][2], schedule[i][3]);
        }
        System.out.println("-----------------------------------------------------------------");
    }
    
    // Function to display schedules based on specific day
    public static void displayByDay(String day) {
        if (schedule == null || numSchedules == 0) {
            System.out.println("No schedule data available.");
            return;
        }
        
        System.out.println("\n=== SCHEDULES ON " + day.toUpperCase() + " ===");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("| %-3s | %-20s | %-15s | %-10s | %-12s |\n", 
                          "No", "Course Name", "Room", "Day", "Hours");
        System.out.println("-----------------------------------------------------------------");
        
        boolean found = false;
        int count = 0;
        
        for (int i = 0; i < numSchedules; i++) {
            if (schedule[i][2].equalsIgnoreCase(day)) {
                count++;
                System.out.printf("| %-3d | %-20s | %-15s | %-10s | %-12s |\n",
                    count, schedule[i][0], schedule[i][1], 
                    schedule[i][2], schedule[i][3]);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("| No schedules found for this day.                          |");
        }
        System.out.println("-----------------------------------------------------------------");
    }
    
    // Function to display schedule by course name
    public static void displayByCourse(String courseName) {
        if (schedule == null || numSchedules == 0) {
            System.out.println("No schedule data available.");
            return;
        }
        
        System.out.println("\n=== SCHEDULES FOR COURSE: " + courseName.toUpperCase() + " ===");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("| %-3s | %-20s | %-15s | %-10s | %-12s |\n", 
                          "No", "Course Name", "Room", "Day", "Hours");
        System.out.println("-----------------------------------------------------------------");
        
        boolean found = false;
        int count = 0;
        
        for (int i = 0; i < numSchedules; i++) {
            if (schedule[i][0].equalsIgnoreCase(courseName)) {
                count++;
                System.out.printf("| %-3d | %-20s | %-15s | %-10s | %-12s |\n",
                    count, schedule[i][0], schedule[i][1], 
                    schedule[i][2], schedule[i][3]);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("| No schedules found for this course.                        |");
        }
        System.out.println("-----------------------------------------------------------------");
    }
    
    public static void main(String[] args) {
        int choice;
        
        do {
            System.out.println("\n=== LECTURE SCHEDULE MANAGER ===");
            System.out.println("1. Input Schedule Data");
            System.out.println("2. Display All Schedules");
            System.out.println("3. Display Schedules by Day");
            System.out.println("4. Display Schedules by Course Name");
            System.out.println("0. Exit");
            System.out.print("Choose menu: ");
            choice = input.nextInt();
            input.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    inputSchedule();
                    break;
                case 2:
                    displayAllSchedules();
                    break;
                case 3:
                    if (schedule != null) {
                        System.out.print("Enter day to search: ");
                        String day = input.nextLine();
                        displayByDay(day);
                    } else {
                        System.out.println("Please input schedule data first.");
                    }
                    break;
                case 4:
                    if (schedule != null) {
                        System.out.print("Enter course name to search: ");
                        String course = input.nextLine();
                        displayByCourse(course);
                    } else {
                        System.out.println("Please input schedule data first.");
                    }
                    break;
                case 0:
                    System.out.println("Thank you for using Lecture Schedule Manager!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}