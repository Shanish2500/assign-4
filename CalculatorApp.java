package Assign4;

public class CalculatorApp {
	public static void main(String[] args) {
		
		class Employee3{
			void CalculateBonus() {
				System.out.println("Employee bonus: 5000");
			}
		}
		
		class Manager extends Employee3{
			void CalculateBonus() {
				System.out.println("Manger bonus: 10000");
			}
		}
		Manager obj = new Manager();
		obj.CalculateBonus();
		
	}

}