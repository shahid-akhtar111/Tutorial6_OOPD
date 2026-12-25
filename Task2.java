package Workshop_2;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Manager mg = new Manager();
		mg.displayInfo();
		mg.displayRole();
		mg.displayDepartment();

	}

}
class Person{
	void displayInfo() {
		System.out.println("Person information.");
	}
}
class Employee extends Person{
	void displayRole() {
		System.out.println("Employee can work.");
	}
}
class Manager extends Employee{
	void displayDepartment() {
		System.out.println("IT department.");
	}
}