class Employee {
    int empId;
    String name;
    double salary;

    void displayDetails() {
        System.out.println("Employee ID : " + empId);
        System.out.println("Employee Name : " + name);
        System.out.println("Salary : " + salary);
    }
}

class Manager extends Employee {
    String department;

    void show() {
        displayDetails();
        System.out.println("Department : " + department);
    }
}

class Developer extends Employee {
    String language;

    void show() {
        displayDetails();
        System.out.println("Programming Language : " + language);
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Manager m = new Manager();
        m.empId = 101;
        m.name = "Arun";
        m.salary = 50000;
        m.department = "HR";

        Developer d = new Developer();
        d.empId = 102;
        d.name = "Ravi";
        d.salary = 60000;
        d.language = "Java";

        System.out.println("Manager Details");
        m.show();

        System.out.println();

        System.out.println("Developer Details");
        d.show();
    }
}