package Assign4;

public class StudentManagement {
	String name;
	int age;
	
	StudentManagement(String name){
		this.name = name;
	}
	
	StudentManagement(String name, int age){
		this.name = name;
		this.age = age;
	}

	public static void main(String[] args) {
		
		StudentManagement obj1 = new StudentManagement("Dhoni");
		
		StudentManagement obj2 = new StudentManagement("Kholi",21);
		StudentManagement obj3 = new StudentManagement("Rohit",21);
		
		System.out.println(obj1.name);
		System.out.println(obj2.name + " " + obj2.age);
		System.out.println(obj3.name + " " + obj3.age);
		

	}

}
