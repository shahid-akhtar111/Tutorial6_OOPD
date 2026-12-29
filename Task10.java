package Workshop5;

public class Task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creating only Computer object
        Computer computer = new Computer();
        computer.startComputer();
        computer = null;
        System.out.println("Computer object is now null");
	}
}

class Computer {

	// Private Processor class
	private class Processor {
		void displayProcessor() {
			System.out.println("Processor is running");
		}
	}

	private Processor processor;

	// Computer constructor
	Computer() {
		processor = new Processor();
		System.out.println("Computer created");
	}

	public void startComputer() {
		processor.displayProcessor();
		System.out.println("Computer started");
	}
}