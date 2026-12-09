import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
    		Scanner input = new Scanner(System.in);
    		double deposit;
    		double withdraw;
    		int PIN =1234;
    		
    		
    		
    		while(true) {
    			
    			
    		
	        System.out.println("MiniBank - ATM");
	        System.out.println(" ");
	        int retry = 0;
	        int pin;
	        do {
		        System.out.println("ПИН код: "+ PIN);
		        System.out.print("Моля,въведете ПИН: ");
		        pin = input.nextInt();
		        
		        if(pin!=PIN) {
		        		retry++;
		        		System.out.println("Грешен ПИН! Остават ви " +(3-retry)+ " опита.");
		        		
		        }
		        if(retry>2) {
		        	System.out.println("Вашият достъп е блокиран!");
		        }
	        }while(retry<3 && pin!=PIN);
	        if(pin==PIN) {
	        	int choice;
	        	System.out.println("Успешен вход!");
	        	
	        
	        do {
	        
	        	
	        	System.out.println("\n===== MINIBANK =====");
	            System.out.println("1. Check balance");
	            System.out.println("2. Deposit money");
	            System.out.println("3. Withdraw money");
	            System.out.println("4. Change PIN");
	            System.out.println("0. Logout");
	            System.out.print("Choose option: ");
	            
	            choice = input.nextInt();
	            
	            switch(choice) {
	            case 0:
	                System.out.println("Успешно излизане!");
	                return;
	            case 1:
	            		System.out.println(Main.balance);
	            		break;
	            
		        case 2:
			    		System.out.println("Deposit an amount: ");
			    		deposit = input.nextDouble();
			    		Main.balance = Main.balance + deposit;
			    		System.out.println("Your new balance is: " + Main.balance);
			    		break;
			    
	            case 3:
	            		
	            		System.out.println("Withdraw an amount: ");
	            		withdraw= input.nextDouble();
	            		Main.balance= Main.balance - withdraw;
	            		System.out.println("Your current balance is: " + Main.balance);
	            		break;
	            		
	            		
	            case 4:
	            		do {
	            		System.out.println("Change your pin: ");
	            		PIN = input.nextInt();
	            		if (PIN < 1000 || PIN > 9999) {
	            	        System.out.println("PIN must contain 4 digits!");
	            	    		}
	            		
	            		}while(PIN<1000 || PIN>9999);
	            		System.out.println("Your new pin is: " + PIN);
	            		break;
	            		
	            
	            		
	            		
	            
	            }
	    
            
        }while(choice!=0 &&choice!=4);
	    
        
        
        }
        	
        
        	
    		} 
        
        
        
        
    }
}
