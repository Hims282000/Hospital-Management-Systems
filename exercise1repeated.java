import java.util.Scanner;

public class exercise1repeated {
    
    public static String categorizedExpense(int expenseAmount){
        if(expenseAmount>500){
            return "Low Expense";
        }
        else if (expenseAmount>500 && expenseAmount<=1999){
            return "Moderate Expense";

        }
        else{
            return "High Expense";

        }
        


    }

    public static void veiwExpense(int expenseAmount, String description){
        System.out.println("Recorded Expense (in Rs.): "+ expenseAmount +"on" +description);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accepting expense details
        System.out.print("Enter expense amount (in Rs.): ");
        int expenseAmount = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter expense description: ");
        String description = sc.nextLine();

        // Menu
        System.out.println("\nExpense Tracker Menu:");
        System.out.println("1. Categorize Expense");
        System.out.println("2. View Expense");
        System.out.println("3. Exit");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                String category = categorizedExpense(expenseAmount);
                System.out.println(description + " falls under the category " + category);
                break;
            case 2:
                veiwExpense(expenseAmount, description);
                break;
            case 3:
                System.out.println("Exiting Expense Tracker.");
                break;
            default:
                System.out.println("Invalid choice! Please enter a valid option.");
        }

        

    }
    
}
