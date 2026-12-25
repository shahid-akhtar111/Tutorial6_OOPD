package Workshop_2;

public class task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Ducks d = new Ducks();
	      d.swim();
	      d.fly();

	}
}

interface Swimables {
    void swim();
}

interface Flyables {
    void fly();
}

class Ducks implements Swimable, Flyables {
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}