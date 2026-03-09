public class Main {
    public static void main(String[] args) {
        Student thisStudent = new Student(99999, "Hanif", 3.5);

        thisStudent.displayStudent();

        System.out.println("GPA from the method:" + thisStudent.getGPA());
    }
}
