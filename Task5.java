package Workshop3;

public class Task5 {

    public static void main(String[] args) {

        XXXCompetitor2 c1 = new BeginnerCompetitor2("Ram", 18, 80);
        XXXCompetitor2 c2 = new IntermediateCompetitor2("Hari", 20, 90);
        XXXCompetitor2 c3 =new AdvancedCompetitor2("Shyam", 22, 100);

        System.out.println("Beginner Overall Score: "+ c1.getOverallScore());
        System.out.println("Intermediate Overall Score: "+ c2.getOverallScore());
        System.out.println("Advanced Overall Score: "+ c3.getOverallScore());
        System.out.println("\nAverage Score: "+ c3.getOverallScore(80, 90, 100));
        System.out.println("Weighted Average: "+ c3.getOverallScore(80, 90, 100, 0.5, 0.3, 0.2));

    }
}

abstract class XXXCompetitor2 {
    private String name;
    private int age;
    private double score;
    
    public XXXCompetitor2(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }

    // Getters and setters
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

    // Overloading: Average of scores
    public double getOverallScore(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3;
    }

    // Overloading: Weighted average
    public double getOverallScore(double s1, double s2, double s3, double w1, double w2, double w3) {
        return (s1 * w1) + (s2 * w2) + (s3 * w3);
    }
}

// Beginner subclass
class BeginnerCompetitor2 extends XXXCompetitor2 {

    public BeginnerCompetitor2(String name, int age, double score) {
        super(name, age, score);
    }

    @Override
    public double getOverallScore() {
        return getScore() * 0.5;
    }
}

// Intermediate subclass
class IntermediateCompetitor2 extends XXXCompetitor2 {
    public IntermediateCompetitor2(String name, int age, double score) {
        super(name, age, score);
    }

    @Override
    public double getOverallScore() {
        return getScore() * 0.75;
    }
}

// Advanced subclass
class AdvancedCompetitor2 extends XXXCompetitor2 {
    public AdvancedCompetitor2(String name, int age, double score) {
        super(name, age, score);
    }

    @Override
    public double getOverallScore() {
        return getScore();
    }
}

