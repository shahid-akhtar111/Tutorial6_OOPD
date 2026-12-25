package Workshop_2;

public abstract class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car cr = new Car();
		cr.start();

	}

}
class Vehicle{
	void start() {
		System.out.println("Vehical started.");
	}
}
class Car extends Vehicle{
	@Override
	void start() {
		System.out.println("Car started.");
	}
	
}