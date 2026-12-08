import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
    		Scanner input1 = new Scanner(System.in);
    		
        System.out.println("MiniBank - ATM");
        System.out.println(" ");
        int retry = 0;
        int pin;
        do {
	        System.out.println("ПИН код:1234");
	        System.out.print("Моля,въведете ПИН: ");
	        pin = input1.nextInt();
	        
	        if(pin!=1234) {
	        		retry++;
	        		System.out.println("Грешен ПИН! Остават ви " +(3-retry)+ " опита.");
	        		
	        }
	        if(retry>2) {
	        	System.out.println("Вашият достъп е блокиран!");
	        }
        }while(retry<3 && pin!=1234);
        if(pin==1234) {
        	int choice;
        	int balance = 500;
        
        do {
        	System.out.println("Успешен вход!");
        	
        	System.out.println("\n===== MINIBANK =====");
            System.out.println("1. Check balance");
            System.out.println("2. Deposit money");
            System.out.println("3. Withdraw money");
            System.out.println("4. Change PIN");
            System.out.println("0. Logout");
            System.out.print("Choose option: ");
            
            choice = input1.nextInt();
            
            switch(choice) {
            case 1:
            		System.out.println(balance);
            		break;
            }
            
            
            
        }while(choice==0);
        
        
        }
        	
        
        	
        
        
        
        
        
    }
}
