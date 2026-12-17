public class StudentDemo {

    public static void main(String[] args) {
        Student student = new Student();

        student.name = "fia";
        student.score = 85;

        Student student2 = new Student();
        student2.name = "tao";
        student2.score = 100;

        Student student3 = new Student();
        student3.name = "kew";
        student3.score = 50;

        System.out.println(student.name + ": " + student.calculateGrade());
        System.out.println(student2.name + ": " + student2.calculateGrade());
        System.out.println(student3.name + ": " + student3.calculateGrade());
    }
}