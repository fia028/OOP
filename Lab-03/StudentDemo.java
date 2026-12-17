public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student("Alice", 85);
        Student student2 = new Student("Bob", 72);

        student1.displayInfo();
        System.out.println("---------------");
        student2.displayInfo();
    }
}
