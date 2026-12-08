import java.util.Scanner;

public class Loans {
	
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        run(sc);
    }
    
    public static void run(Scanner sc) {
    	int choice;
    	
    	do {
            System.out.println("\n===== LOANS =====");
            System.out.println("Choose loan type:");
            System.out.println("1. Personal Loan");
            System.out.println("2. Car Loan");
            System.out.println("3. Business Loan");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            if (!sc.hasNextLine()) {
                break;
            }
            choice = sc.nextInt();
            
            if(choice == 0) {
            	break;
            }
            else if (choice != 1 && choice != 2 && choice != 3) {
            	continue;
            }
            
            double rate = getInterestRate(choice);
            
            System.out.print("\nEnter amount: ");
            double amount = sc.nextDouble();
            System.out.print("Enter years: ");
        	int years = sc.nextInt();
        	
        	double interest = calculateInterest(amount, rate, years);
        	double total = amount + interest;
        	double monthly = calculateMonthlyPayment(total, years);
        	
        	showResult(amount, rate, interest, total, monthly, years);
        } while (true);
    }
    
    public static double getInterestRate(int loanType) {
    	if (loanType == 1) {
            return 0.05;
        } else if (loanType == 2) {
            return 0.07;
        } else {
            return 0.09;
        }
    }
    
    public static double calculateInterest(double amount, double rate, int years) {
    	return amount * rate * years;
    }
    
    public static double calculateMonthlyPayment(double total, int years) {
    	return total / (years * 12);
    }
    
    public static void showResult(double amount, double rate, double interest, double total, double monthly, int years) {
    	System.out.println("\n========= RESULT =========");
    	System.out.println("Loan amount: " + amount + " EUR");
    	System.out.println("Annual interest: " + (rate * 100) + " %");
    	System.out.println("Total interest: " + interest + " EUR");
    	System.out.println("Total repayment: " + total + " EUR");
    	System.out.println("Monthly payment: " + monthly + " EUR");
    	System.out.println("Number of payments: " + (years * 12));
    }
}
