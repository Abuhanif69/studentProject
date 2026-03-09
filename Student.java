public class Student {
    int id;
    String name;
    double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public double getGPA() {
        return gpa;
    }

    public void displayStudent() {
        System.out.println("Student ID:" + id);
        System.out.println("Student Name:" + name);
        System.out.println("Student GPA:" + gpa);
    }
}
