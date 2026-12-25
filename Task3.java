package Workshop3;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Name1 nm = new Name1("Shahid", "Akhtar");
		System.out.println("First name:" +nm.getFirstName());
		System.out.println("Last name:" +nm.getLastName());

	}

}
class Name1{
	private final String FN;
	private final String LN;
	
	
	public Name1(String FN, String LN) {
		this.FN = FN;
		this.LN = LN;
	}
	
	public String getFirstName() {
		return FN;
	}
	 public String getLastName() {
		 return LN;
	 }
}