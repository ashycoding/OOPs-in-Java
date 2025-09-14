class Employe {

    private String name;
    private int age;

    public Employe(String name, int age) {
        try {
            if (age < 18) {
                throw new IllegalArgumentException("Age must be 18 or above.");
            }
            this.name = name;
            this.age = age;
        } catch (IllegalArgumentException e) {
            System.out.println("Error while creating employee: " + e.getMessage());
            // Default values if invalid
            this.name = "Unknown";
            this.age = 18;
        }
    }
    public void setAge(int age) {
        try {
            if (age < 18) {
                throw new IllegalArgumentException("Age must be 18 or above.");
            }
            this.age = age;
        } catch (IllegalArgumentException e) {
            System.out.println("Error while setting age: " + e.getMessage());
        }
    }

    public void displayInfo() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Age: " + age);
    }
}
public class EmployeEH {
    public static void main(String[] args) {
        // Valid employee
        Employe e1 = new Employe("Alice", 25);
        e1.displayInfo();

        // Invalid employee (handled by try-catch)
        Employe e2 = new Employe("Bob", 15);
        e2.displayInfo();

        // Update with invalid age
        e1.setAge(12);
        e1.displayInfo();
    }
}