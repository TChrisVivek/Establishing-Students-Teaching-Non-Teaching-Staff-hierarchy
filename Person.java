// Person.java
public class Person {
    // Static counter to ensure a unique ID for each person
    private static int nextIdCounter = 1;

    protected int id;
    protected String name;

    // Constructor to initialize a person with a name and assign a unique ID
    public Person(String name) {
        this.id = nextIdCounter++; // Assign the current counter value, then increment it
        this.name = name;
    }

    // Getter for the ID
    public int getId() {
        return id;
    }

    // Getter for the name
    public String getName() {
        return name;
    }

    // Method to display the core details. Use print to allow extension by subclasses.
    public void displayDetails() {
        System.out.print("ID: " + this.id + ", Name: " + this.name);
    }
}