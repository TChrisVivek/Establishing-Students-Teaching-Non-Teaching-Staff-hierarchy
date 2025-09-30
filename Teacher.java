// Teacher.java
public class Teacher extends Person {
    private String subjectTaught;

    // Constructor
    public Teacher(String name, String subjectTaught) {
        super(name); // Call the Person class constructor
        this.subjectTaught = subjectTaught;
    }

    // Override the parent method for teacher-specific details
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call the parent method
        System.out.println(", Subject: " + this.subjectTaught + ", Role: Teacher");
    }
}