package Workshop3;
public class Task4 {

    public static void main(String[] args) {

        XXXCompetitor1 c1 = new BeginnerCompetitor("Ram", 18, 80);
        XXXCompetitor1 c2 =new IntermediateCompetitor("Hari", 20, 80);
        XXXCompetitor1 c3 =new AdvancedCompetitor("Shyam", 22, 80);
        System.out.println("Beginner Score: " + c1.getOverallScore());
        System.out.println("Intermediate Score: " + c2.getOverallScore());
        System.out.println("Advanced Score: " + c3.getOverallScore());
    }
}

abstract class XXXCompetitor1 {
    private String name;
    private int age;
    private double score;

    public XXXCompetitor1(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;

    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // Abstract method
    public abstract double getOverallScore();

}

// Beginner subclass
class BeginnerCompetitor extends XXXCompetitor1 {

    public BeginnerCompetitor(String name, int age, double score) {
        super(name, age, score);
    }

    @Override
    public double getOverallScore() {
        return getScore() * 0.5;
    }
}

// Intermediate subclass
class IntermediateCompetitor extends XXXCompetitor1 {

    public IntermediateCompetitor(String name, int age, double score) {
        super(name, age, score);
    }

    @Override
    public double getOverallScore() {
        return getScore() * 0.75;

    }
}

// Advanced subclass
class AdvancedCompetitor extends XXXCompetitor1 {
    public AdvancedCompetitor(String name, int age, double score) {
        super(name, age, score);

    }

    @Override
    public double getOverallScore() {
        return getScore();
    }
}
