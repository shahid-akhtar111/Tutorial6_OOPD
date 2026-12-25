package Workshop3;
public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        XXXCompetitor3 c1 = new XXXCompetitor3(101);
        c1.displayCompetitor();

        NewCompetitionRules obj = new NewCompetitionRules();
        obj.displayRules();

	}
}

class XXXCompetitor3 {

    // Final variable
    final int competitorID;
    XXXCompetitor3(int competitorID) {
        this.competitorID = competitorID;
    }

    void displayCompetitor() {
        System.out.println("Competitor ID: " + competitorID);

    }
}


class CompetitionRules {

    final void displayRules() {
        System.out.println("\nCompetition Rules:");
        System.out.println("1. Follow competition rules.");
        System.out.println("2. Respect all competitors.");
        System.out.println("3. No cheating is allowed.");
    }
}

class NewCompetitionRules extends CompetitionRules {

    // Cannot override displayRules() because it is final.
}