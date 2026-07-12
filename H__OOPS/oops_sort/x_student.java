// File: Student.java
public class x_Student{

    private String name;
    private int age;
    private int rollNumber;
    
    // Default constructor
    public x_Student() {
        this("Unknown", 0, 0); // Call parameterized constructor
    }
    
    // Parameterized constructor
    public x_Student(String name, int age, int rollNumber) {
        setName(name);
        setAge(age);
        setRollNumber(rollNumber);
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Name cannot be null or empty");
        }
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Age must be between 0 and 120");
        }
    }
    
    public int getRollNumber() {
        return rollNumber;
    }
    
    public void setRollNumber(int rollNumber) {
        if (rollNumber > 0) {
            this.rollNumber = rollNumber;
        } else {
            System.out.println("Roll number must be positive");
        }
    }
    
    public void displayInfo() {
        System.out.println("Student Information:");
        System.out.println("  Name: " + name);
        System.out.println("  Age: " + age);
        System.out.println("  Roll Number: " + rollNumber);
    }
}