// Staff.java
public class Staff extends Person {
    private String role;

    // Constructor
    public Staff(String name, String role) {
        super(name); // Call the Person class constructor
        this.role = role;
    }

    // Override the parent method for staff-specific details
    @Override
    public void displayDetails() {
        super.displayDetails(); // Call the parent method
        System.out.println(", Department Role: " + this.role + ", Role: Non-Teaching Staff");
    }
}