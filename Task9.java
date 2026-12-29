package Workshop5;
import java.util.ArrayList;

public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Team team = new Team();
		team.displayTeam();
		team = null;
		System.out.println("Team object is noe null");
	}
}

class Player{
	private String name;
	
	Player(String name){
		this.name = name;
	}
	
	public void displayPlayer() {
		System.out.println("Player:" +name);
	}
}

class Team{
	private ArrayList<Player> players;
	Team(){
		
		players = new ArrayList<>();
		//Creating Player objects internally
		players.add(new Player("Shahid"));
		players.add(new Player("Rahul"));
		players.add(new Player("Irfan"));
	}
	public void displayTeam() {
		for (Player p : players) {
			p.displayPlayer();
		}
	   
	}
}
