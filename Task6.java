package Workshop_2;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car2 c = new Car2();
        c.start();

	}

}
class Vehicle2{
	void start() {
		System.out.println("Vehicle starts.");
	}
}
class Car2 extends Vehicle2 {
    @Override
    void start() {
        super.start();
        System.out.println("Car started.");
    }
}
