import java.util.Scanner;

public class Savings {
    public static void main(String[] args) {
        System.out.println("========= SAVINGS=========");
        Scanner input = new Scanner(System.in);
        double rate = 0.0;
        double balance = 0.0;
        double monthlyDeposit = 0.0;
        int years = 0;
        int choice = 0;
        String interestRate = "";
        String plan = "";

        do {
        System.out.print("Enter starting amount: ");
        balance = input.nextDouble();
        if (balance < 0) {
            System.out.println("Amount cannot be negative. Please try again.");
        }
        } while(balance < 0);
        double start = balance;
        do {
        System.out.print("Enter monthly deposit: ");
        monthlyDeposit = input.nextDouble();
        if (monthlyDeposit < 0) {
            System.out.println("Amount cannot be negative. Please try again.");
        }
        } while(monthlyDeposit < 0);
        do {
        System.out.println("Choose savings plan: ");
        System.out.println("1. Standard (2%)");
        System.out.println("2. Premium (4%)");
        System.out.println("3. Long-term (6%)");
        System.out.print("Choose: ");
        choice = input.nextInt();
        switch (choice) {
        case 1:
        	plan = "Standard";
        	interestRate = "2%";
            rate = 0.02;
            break;
        case 2:
        	plan = "Premium";
        	interestRate = "4%";
            rate = 0.04;
            break;
        case 3:
        	plan = "Long-term";
        	interestRate = "6%";
            rate = 0.06;
            break;
        default:
        	System.out.println("Invalid choice! Please select plan 1, 2, or 3.");
        	break;
        }
        } while (choice < 1 || choice > 3);
        	
        do {
            System.out.print("Enter number of years: ");
            years = input.nextInt();
            if (years <= 0) {
                System.out.println("Number of years cannot be negative or 0. Please try again.");
            }
        } while (years <= 0);
        
        System.out.println("========= SAVINGS RESULT =========");
        System.out.println("Starting amount: " + balance);
        System.out.println("Monthly deposit: " + monthlyDeposit);
        System.out.println("Savings plan: " + plan);
        System.out.println("Interest rate: " + interestRate);
        System.out.println("Duration: " + years);
        
        
        
        
        
        for (int i = 1; i <= years; i++) {
            balance = balance + monthlyDeposit * 12;
            balance = balance + balance * rate;
            System.out.println("Year " + i + ": " + balance);
        }
        double total = start + (monthlyDeposit * years * 12);
        System.out.println("Total deposited: " + total);
        double interest = balance - total;
        System.out.println("Interest earned: " + interest);
        double finalBalance = total + interest;
        System.out.println("Final balance: " + finalBalance);
        
        input.close();
    }
}
