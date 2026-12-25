package Workshop3;
public class Task1 {

    public static void main(String[] arg) {

        XXXCompetitor xc = new XXXCompetitor();
        xc.setCompetitorID(654);
        xc.setLevel("Beginner");
        xc.setCountry("Nepal");

        Name n = new Name();
        n.setFirstName("Shahid");
        n.setLastName("Akhtar");

        xc.setName(n);
        xc.getOverallScore();
    }
}

class XXXCompetitor {
    private int competitorID;
    private Name name;
    private String level;
    private String country;

    // Default constructor
    public XXXCompetitor() {
    }

    // Parameterized constructor
    public XXXCompetitor(int competitorID, Name name,String level, String country) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int competitorID) {
        if (competitorID >= 0) {
            this.competitorID = competitorID;
        } else {
            System.out.println("ID cannot be negative!");
        }
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void getOverallScore() {

        System.out.println("The ID is: " + getCompetitorID());
        System.out.println("The name is: "+ getName().getFirstName() + " "+ getName().getLastName());
        System.out.println("The level is: " + getLevel());
        System.out.println("The country is: " + getCountry());
    }
}

class Name {

    private String firstName;
    private String lastName;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
