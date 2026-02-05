//3. Create an abstract class Employee with: -
//An abstract method calculateSalary()
//A concrete method displayDetails()
//Create two subclasses: -
//FullTimeEmployee
//PartTimeEmployee
//Override calculateSalary() in both classes and demonstrate runtime polymorphism.

abstract class Employee {
    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employee {
    double calculateSalary() {
        return 500000;
    }
}

class PartTimeEmployee extends Employee {
    double calculateSalary() {
        return 200000;
    }
}

public class TestEmployee {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee();
        Employee e2 = new PartTimeEmployee();

        e1.displayDetails();
        e2.displayDetails();
    }
}