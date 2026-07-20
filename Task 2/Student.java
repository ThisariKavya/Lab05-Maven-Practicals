public class Student {

    String name;
    int age;
    String course;

    public Studepublic class Student {

    String name;
    int age;
    String course;

    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
    }

    public static void main(String[] args) {

        Student student = new Student("Thisari", 21, "Information Technology");

        student.display();
    }
}nt(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public void display() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
    }

    public static void main(String[] args) {

        Student student = new Student("Thisari", 21, "Information Technology");

        student.display();
    }
}