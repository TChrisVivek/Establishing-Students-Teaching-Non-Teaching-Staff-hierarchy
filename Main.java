// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("--- School Management System ---");

        // Create objects of each class
        Student student1 = new Student("Alice Johnson", "10th");
        Teacher teacher1 = new Teacher("Robert Davis", "Mathematics");
        Staff staff1 = new Staff("Carol White", "Librarian");
        
        System.out.println("\nDisplaying Details:");
        student1.displayDetails();
        teacher1.displayDetails();
        staff1.displayDetails();

        // Demonstrate using inherited getId() for other operations
        System.out.println("\nCreating Attendance Record...");
        AttendanceRecord record = new AttendanceRecord(student1.getId(), "2025-09-30", "Present");
        record.displayRecord();
    }
}