import java.util.Scanner;

public class practice1 {
    public static void displayTask(String taskName,int estimatedMinutes){
        System.out.println ("Task: " + taskName);
        int hours = estimatedMinutes/ 60;
        int minutes = estimatedMinutes% 60;
        System.out.println ("Time Required: " + hours + " hours and " + minutes + " minutes");
    }
    public static String categorizeTask(int estimatedMinutes) {   
        String taskType;
        if (estimatedMinutes <= 30) {
            taskType = "Quick Task";
        } else if (estimatedMinutes <= 120) {
            taskType = "Single Session Task";
        } else if (estimatedMinutes <= 300) {
            taskType = "Half Day Task";
        } else {
            taskType = "Full Day Task";
        }
        return taskType;}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== TaskBuddy Application ===");
        System.out.println("Enter task name: ");
        String taskName = scanner.nextLine();
        System.out.println("Estimated minutes for the task: ");
        int estimatedMinutes = scanner.nextInt();
        int choice;
        do {
            System.out.println("\nSelect an option:");
            System.out.println("1.Display Task Details");
            System.out.println("2.Categorize Task Type");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice= scanner.nextInt();
            switch (choice) {
                case 1:
                    displayTask(taskName, estimatedMinutes);
                    break;
                case 2:
                    String taskType = categorizeTask(estimatedMinutes);
                    System.out.println(taskType);
                    break;
                case 3:
                    System.out.println("Exiting App!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }while (choice!=3);

        
    }
    
}
