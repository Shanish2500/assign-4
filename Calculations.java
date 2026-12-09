package Assign4;

public class Calculations {
	
	int add(int a, int b) {
		return a + b;
	}
	
	double add(double a, double b) {
		return a + b;
	}

	public static void main(String[] args) {
	
		Calculations obj = new Calculations();
	System.out.println(obj.add(10, 20));
	System.out.println(obj.add(20.0, 30.2));

	}

}