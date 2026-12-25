package Workshop_2;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WashingMachine w = new WashingMachine();
	     w.turnOn();
	     w.operate();

	}

}
abstract class Appliance {
    void turnOn() {
        System.out.println("Appliance is turned on.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {
    void operate() {
        System.out.println("Washing machine is operating.");
    }
}
