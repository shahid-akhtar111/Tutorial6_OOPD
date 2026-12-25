package Workshop3;

public class Task8 {

	public static void main(String[] args) {
		
		//Upcasting
		System.out.println("Advanced Competitor:");
		XXXCompetitor4 c = new AdvancedCompetitor1();
		c.getOverallScore();

		System.out.println("\nArchery Competitor:");
		XXXCompetitor4 c1 = new ArcheryCompetitor();
		c1.getOverallScore();
	}
}

class XXXCompetitor4 {
	void getOverallScore() {
		System.out.println("Overall score of competitor");
	}
}

class AdvancedCompetitor1 extends XXXCompetitor4 {

	@Override
	void getOverallScore() {
		System.out.println("Overall score of Advanced Competitor: 90");
	}

	void displayAdvancedDetails() {
		System.out.println("This is an Advanced Competitor.");
	}
}

class ArcheryCompetitor extends XXXCompetitor4 {

	@Override
	void getOverallScore() {
		System.out.println("Overall score of Archery Competitor: 95");
	}

	// Specific method of ArcheryCompetitor
	void displayArcheryDetails() {
		System.out.println("This competitor participates in Archery.");
	}
}
