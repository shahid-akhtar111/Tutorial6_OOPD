package Workshop_2;

public class Task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C c = new C();
		c.show();

	}

}
interface A{
	default void show() {
		System.out.println("This is A.");
	}
}

interface B{
	default void show() {
		System.out.println("This is B.");
	}
}
class C implements A,B{
	public void show() {
		A.super.show();
		B.super.show();
	}
}