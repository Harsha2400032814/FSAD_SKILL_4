public class Main4 {

    public static void main(String[] args) {

        // Constructor Injection
        Student s = new Student(101, "Harsha");

        // Setter Injection
        s.setCourse("CSE");
        s.setYear(2);

        s.display();
    }
}