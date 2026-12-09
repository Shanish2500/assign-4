package Assign4;
import java.util.Scanner;

public class BankingApplication {
	private String name = "shanish";
	private int balance= 15000;

	void CheckBalance(int amount) {
		if(amount<=0) {
			System.out.println("invalid amount");
		}else if(amount > balance) {
			System.out.println("insufficient balance");
		}else {
			balance = balance - amount;
			System.out.println("withdrawal successful");
		}
	}

	public int GetBlance() {
		return balance;
	}

	public String GetName() {
		return name;
	}


		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			
			BankingApplication obj = new BankingApplication();
			
			System.out.println("Enter withdrawal  amount: ");
			int amount = sc.nextInt();
			
			obj.CheckBalance(amount);
		
			System.out.println("holders name " + obj.GetName());
			System.out.println("available balance" + obj.GetBlance());
			
			
		}

	}