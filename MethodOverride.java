package Assign4;

public class MethodOverride {


	public static void main(String[] args) {
		
		
		class Employee{
			void DisplayDetails() {
				System.out.println("salary " + 50000);
			}
		}
		
		class Developer extends Employee{
			void DisplayDetails() {
				System.out.println("salary " + 10000);
			}
		}
		
		Employee obj1 = new Employee();
		obj1.DisplayDetails();
		
		Developer obj2 = new Developer();
		obj2.DisplayDetails();

		
	}

}