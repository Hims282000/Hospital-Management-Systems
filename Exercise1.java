import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int expenseAmount= scanner.nextInt();
        System.out.println("Enter expense amount (in Rs.) : "+expenseAmount );
        String  typeofExpense = scanner.nextLine();
        System.out.println("Enter the expense description");


        switch (expenseAmount) {
            case 1:
            if(expenseAmount<500){
                System.out.println("Low Expennse ");
            }
            break;
            case 2:
            if(expenseAmount>=500 && expenseAmount<=1999){
                System.out.println("Moderate Expense");
                System.out.println("Recorded expense : " +expenseAmount +"on"+ typeofExpense);

            }
            case 3:
            if(expenseAmount>2000){
                System.out.println("High Expense ");
            }
        
            default:
            
                break;
        }


    }
    
}
