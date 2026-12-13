package workshop2;

class Person {
    void displayInfo() {
        System.out.println("Person info displayed.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Employee role displayed.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Manager department displayed.");
    }
}

public class q2 {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}