public class OOPs {
    public static void main(String[] args) {
      SeniorManager m= new SeniorManager();
      m.setSeniorManagerDetails("Ashok", 154,254000.50,"Java Developer", 4);
      m.displaySeniorManagerDetails();

        Calculator calc = new Calculator();

        System.out.println(calc.add(5, 10));       // calls add(int, int)
        System.out.println(calc.add(5.5, 10.2));   // calls add(double, double)
        System.out.println(calc.add(1, 2, 3));     // calls add(int, int, int)

        Car myCar;  // reference of type Car

        myCar = new Tesla();
        myCar.start();   // Tesla’s version runs
        myCar.drive();   // Tesla’s version runs

        myCar = new BMW();
        myCar.start();   // BMW’s version runs
        myCar.drive();   // BMW’s version runs

    }
}
    class Animal{
        String colour;

        void eats(){
            System.out.println("Eats");
        }

        void breathe(){
            System.out.println("Breathes");
        }

    }

    class Fish extends Animal{
        void swim(){
            System.out.println("swims");
        }
    }

    class Mammal extends Animal{
        void walk(){
            System.out.println("can walk");

        }
        void barks(){
            System.out.println(" Doesn't Bark");
        }
    }

    class Dog extends Mammal{
        void barks(){
            System.out.println("Barks");
        }
    }

    class Birds extends Animal{
        void fly(){
            System.out.println("Can fly");
        }
        void barks(){
            System.out.println(" Doesn't Bark");
        }
    }

    class Employee{
        String name;
        int id;
        double salary;

        public Employee(){
            System.out.println("Employee Constructor is called");
        }

        public void setEmployeeDetails(String name, int id, double salary){
            this.name=name;
            this.id= id;
            this.salary=salary;
        }

        public void displayDetails(){
            System.out.println("Name : "+ name);
            System.out.println("Id : "+ id);
            System.out.println("Salary : "+ salary);
        }

    }

    class Manager extends Employee{
        String department;

        public void setManagerDetails(String name, int id, double salary, String department){
            this.name= name;
            this.id= id;
            this.salary=salary;
            this.department=department;
        }

        public void displayManagerDetails(){
            displayDetails();
            System.out.println("Department : "+ department);
        }
    }

class SeniorManager extends Manager{
    int teamSize;

    public void setSeniorManagerDetails(String name, int id, double salary, String department, int teamSize){
        this.name= name;
        this.id= id;
        this.salary=salary;
        this.department=department;
        this.teamSize=teamSize;
    }

    public void displaySeniorManagerDetails(){
        displayManagerDetails();
        System.out.println("Team Size : "+ teamSize);

    }
}

//Compile time Polymorphism

class Calculator {
// Overloaded methods with different parameter lists

int add(int a, int b) {
    return a + b;
}

double add(double a, double b) {
    return a + b;
}

int add(int a, int b, int c) {
    return a + b + c;
}
}

class Car {
    void start() {
        System.out.println("Car is starting...");
    }

    void drive() {
        System.out.println("Car is driving...");
    }
}

class Tesla extends Car {
    @Override
    void start() {
        System.out.println("Tesla starts silently with electric power");
    }

    @Override
    void drive() {
        System.out.println("Tesla drives in autopilot mode");
    }
}

class BMW extends Car {
    @Override
    void start() {
        System.out.println("BMW starts with a powerful engine roar");
    }

    @Override
    void drive() {
        System.out.println("BMW drives with sporty performance");
    }
}


