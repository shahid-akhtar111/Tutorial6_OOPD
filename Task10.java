package Workshop3;
import java.util.ArrayList;

public class Task10 {
	public static void main(String[] args) {

		Competitor ac = new ArcheryCompetitor1();
		Competitor ec = new EsportsCompetitor();
		Competitor sc = new ShootingCompetitor();
		Competitor adv = new AdvancedCompetitor4();
		
		ArrayList<Competitor> list = new ArrayList<Competitor>();
		list.add(ac);
		list.add(ec);
		list.add(sc);
		list.add(adv);

		//instanceof and Downcasting
		for (Competitor c : list) {
			c.getFullDetails();

			if (c instanceof ArcheryCompetitor1) {
				((ArcheryCompetitor1) c).archery();
			} else if (c instanceof EsportsCompetitor) {
				((EsportsCompetitor) c).esports();
			} else if (c instanceof ShootingCompetitor) {
				((ShootingCompetitor) c).shooting();
			} else if (c instanceof AdvancedCompetitor4) {
				((AdvancedCompetitor4) c).extraTraining();
			}
			System.out.println();
		}
	}
}
// Parent Class
class Competitor {

	public void getFullDetails() {
		System.out.println("I am competitor full details");
	}
}

class ArcheryCompetitor1 extends Competitor {
	@Override
	public void getFullDetails() {
		System.out.println("I am Archery full detail competitor");
	}
	public void archery() {
		System.out.println("I am archery");
	}
}

class EsportsCompetitor extends Competitor {
	@Override
	public void getFullDetails() {
		System.out.println("I am Esports full detail competitor");
	}
	public void esports() {
		System.out.println("I am esports");
	}
}

class ShootingCompetitor extends Competitor {
	@Override
	public void getFullDetails() {
		System.out.println("I am Shooting full details competitor");
	}
	public void shooting() {
		System.out.println("I am shooter");
	}
}

class AdvancedCompetitor4 extends Competitor {
	@Override
	public void getFullDetails() {
		System.out.println("I am Advanced full details competitor");
	}
	public void extraTraining() {
		System.out.println("Advanced competitor is doing extra training");
	}
}