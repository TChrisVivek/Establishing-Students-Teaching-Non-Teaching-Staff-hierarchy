// Student.java
public class Student extends Person {
    private String gradeLevel;

    // Constructor calls the parent constructor and sets its own field
    public Student(String name, String gradeLevel) {
        super(name); // Call the Person class constructor
        this.gradeLevel = gradeLevel;
    }

    // Override the parent method to add more specific details
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call the parent method to print ID and Name
        System.out.println(", Grade: " + this.gradeLevel + ", Role: Student");
    }
}