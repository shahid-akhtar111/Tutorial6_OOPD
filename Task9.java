package Workshop_2;

public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Duck d = new Duck();

        d.swim();
        d.fly();

	}
}

interface Swimable {
    void swim();
}

interface Flyable1 {
    void fly();
}

class Duck implements Swimable, Flyable1 {
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void fly() {
        System.out.println("Duck is flying.");
    }
}