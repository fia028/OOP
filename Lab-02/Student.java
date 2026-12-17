public class Student {

    String name;
    double score;

    String calculateGrade() {
        if (score > 80)
            return "A";
        if (score > 70)
            return "b";
        if (score > 60)
            return "c";
        if (score > 50)
            return "D";
        return "F";
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + calculateGrade());
    }
}
