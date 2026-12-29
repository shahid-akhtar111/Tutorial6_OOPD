package Workshop5;

public class Task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  // Creating Engine independently
        Engine engine = new Engine();

        // Passing Engine object to Car
        Car car = new Car(engine);
        car.startCar();

        // Removing Car reference
        car = null;
        System.out.println("\nAfter removing Car:");

        // Engine still exists
        engine.startEngine();
	}

}

//Engine class
class Engine {

 public void startEngine() {
     System.out.println("Engine started");
 }
}

//Car class
class Car {
	
 private Engine engine;

 // Constructor injection
 Car(Engine engine) {
     this.engine = engine;
 }

 public void startCar() {

     engine.startEngine();
     System.out.println("Car started");
 }
}