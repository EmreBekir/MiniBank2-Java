import java.util.Scanner;

public class Savings {
    public static void main(String[] args) {
        System.out.println("========= SAVINGS=========");
        Scanner input = new Scanner(System.in);
        double rate = 0.0;
        String interestRate = "";
        String plan = "";

        
        System.out.print("Enter starting amount: ");
        double balance = input.nextDouble();
        double start = balance;
        System.out.print("Enter monthly deposit: ");
        double monthlyDeposit = input.nextDouble();
        System.out.println("Choose savings plan: ");
        System.out.println("1. Standard (2%)");
        System.out.println("2. Premium (4%)");
        System.out.println("3. Long-term (6%)");
        System.out.print("Choose: ");
        int choice = input.nextInt();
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
        }
            System.out.print("Enter number of years: ");
            int years = input.nextInt();
        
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
    }
}
