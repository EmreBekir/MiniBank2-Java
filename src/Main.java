import java.util.Scanner;



public class Main {
	public static double balance = 1000;
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;
<<<<<<< HEAD
        double balance = 1000;

=======
        
>>>>>>> branch 'main' of https://github.com/EmreBekir/MiniBank2-Java.git
        do {
            System.out.println("\n===== MINIBANK =====");
            System.out.println("1. Loans");
            System.out.println("2. Savings");
            System.out.println("3. Transfers");
            System.out.println("4. ATM");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            if (!sc.hasNextLine()) {
                break;
            }
            choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    Loans.main(args);
                    break;
                case "2":
                    Savings.main(args);
                    break;
                case "3":
                    Transfers.main(args);
                    break;
                case "4":
                    ATM.main(args);
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (!choice.equals("0"));

        sc.close();
        
    }
}
