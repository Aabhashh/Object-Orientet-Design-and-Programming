package WorkShopSecond;

class Person {
    void displayInfo() { System.out.println("Person: displayInfo() called"); }
}
class Employee extends Person {
    void displayRole() { System.out.println("Employee: displayRole() called"); }
}
class Manager extends Employee {
    void displayDepartment() { System.out.println("Manager: displayDepartment() called"); }
}
public class MultilevelInheritance {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayInfo();
        m.displayRole();
        m.displayDepartment();
    }
}