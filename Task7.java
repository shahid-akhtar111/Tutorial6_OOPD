package Workshop5;

public class Task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Duck d = new Duck();
		WoodenDuck w = new WoodenDuck();
		
		d.swim();
		d.quack();
		w.swim();
	}
}

//Swimming interface
interface Swimmable{
	void swim();
}

//Quacking interface
interface Quackable{
	void quack();
}

//Normal duck
class Duck implements Swimmable, Quackable  {
    public void swim() {
        System.out.println("Duck is Swimming.");
    }

    public void quack() {
        System.out.println("Duck is Quacking.");
    }
}

//Wooden duck
class WoodenDuck implements Swimmable {
  
    public void swim() {
        System.out.println("Wooden ducks don't quack.");
    }
}