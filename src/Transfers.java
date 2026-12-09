import java.util.Scanner;

public class Transfers {
	
	
	
    public static void main(String[] args) {
        System.out.println("=====MiniBank - Transfers====");
        
        
<<<<<<< HEAD
        double balance.main(args);
=======
        double balance = Main.balance;
>>>>>>> branch 'main' of https://github.com/EmreBekir/MiniBank2-Java.git
        double amount;
        double fee=0;
        double total;
        double convertedAmount;

        String recipient;
        String accountNumber;

        int choice;
        int currency;
        
       
        do {
        	
            
        	
        System.out.println("1. Internal transfer");
        System.out.println("2. Domestic transfer");
        System.out.println("3. International transfer");
        System.out.println("4. Currency converter");
        System.out.println("5. Check balance");
        System.out.println("0.Back to main menu");
        
        System.out.println("Select an operation:");
        

    	Scanner s = new Scanner(System.in);
         choice = s.nextInt();
         
        }while(choice<0 || choice >5);
        
        
        switch (choice) {
        case 1:
        	System.out.println("===Internal Transfer===");
        	
        	Scanner a1 = new Scanner(System.in);
        	System.out.println("Enter the name of the recipient: ");
            recipient = a1.nextLine();
            
            Scanner a2= new Scanner(System.in);
        	System.out.println("Enter the IBAN: ");
            accountNumber = a2.nextLine();
        	
            
            do {
        	Scanner s1 = new Scanner(System.in);
        	System.out.println("Enter an amount for your internal transfer");
            amount = s1.nextInt();
            total = amount;
            
            
            
            if(total<= balance) {
            	
            	System.out.println("Transfer fee:"+ fee);
                System.out.println("Total cost: "+total);
                
                
            	System.out.println("Successful operation!");
            	balance = balance - total;   
            	System.out.println("Current balance: "+ balance);
            	
            
            }
            else {
            	System.out.println("Invalid operation-not enough balance");
            	System.out.println("Balance: "+ balance + "Total amount for transfer: "+ total);
            }
            
            }while(total>balance);
           
            
            
          
        	
        	break;
        case 2:
        	System.out.println("===Domestic Transfer===");
        	
System.out.println("===Internal Transfer===");
        	
        	Scanner b1 = new Scanner(System.in);
        	System.out.println("Enter the name of the recipient: ");
            recipient = b1.nextLine();
            
            Scanner b2= new Scanner(System.in);
        	System.out.println("Enter the IBAN: ");
            accountNumber = b2.nextLine();
        	
            
            do {
        	Scanner s2 = new Scanner(System.in);
        	System.out.println("Enter an amount for your internal transfer");
            amount = s2.nextInt();
            fee=amount * 0.01;
            total = amount + fee;
            
            
            
            if(total<= balance) {
            	
            	System.out.println("Transfer fee:"+ fee);
                System.out.println("Total cost: "+total);
                
                
            	System.out.println("Successful operation!");
            	balance = balance - total;   
            	System.out.println("Current balance: "+ balance);
            	
            
            }
            else {
            	System.out.println("Invalid operation-not enough balance");
            	System.out.println("Balance: "+ balance + "Total amount for transfer: "+ total);
            }
            
            }while(total>balance);
           
            break;
        case 3:
System.out.println("===Internal Transfer===");
        	
        	Scanner c1 = new Scanner(System.in);
        	System.out.println("Enter the name of the recipient: ");
            recipient = c1.nextLine();
            
            Scanner c2= new Scanner(System.in);
        	System.out.println("Enter the IBAN: ");
            accountNumber = c2.nextLine();
        	
            
            do {
        	Scanner s1 = new Scanner(System.in);
        	System.out.println("Enter an amount for your internal transfer");
            amount = s1.nextInt();
            fee = amount*0.02;
            total = amount + fee;
            
            
            
            if(total<= balance) {
            	
            	System.out.println("Transfer fee:"+ fee);
                System.out.println("Total cost: "+total);
                
                
            	System.out.println("Successful operation!");
            	balance = balance - total;   
            	System.out.println("Current balance: "+ balance);
            	
            
            }
            else {
            	System.out.println("Invalid operation-not enough balance");
            	System.out.println("Balance: "+ balance + "Total amount for transfer: "+ total);
            }
            
            }while(total>balance);
           
            
            	break;
      
            
           
        case 4:
        	System.out.println("===Currency converter===");
        	
        	
        	
        	break;
        case 5:
        	System.out.println("===Check balance===");
        	
        	System.out.println("Your current balance is: "+balance);
        	
        	break;
        case 0:
        	System.out.println("Back...");
        	Main.main(args);
        	break;
        default:
        	System.out.println("===Invalid operation===");
        	break;
        	
        	
        	
        }
        
        
    }
}
