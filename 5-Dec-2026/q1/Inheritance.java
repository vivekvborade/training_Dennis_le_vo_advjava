class Person{
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person{
    int employeeID;
    double salary;

    Employee(String name, int age, int employeeID, double salary){
        super(name, age);
        this.employeeID = employeeID;
        this.salary = salary;
    }
}

class Manager extends Employee{
    String department;
    int teamSize;

    Manager(String name, int age, int employeeID, double salary, String department, int teamSize){
        super(name, age, employeeID, salary);
        this.department = department;
        this.teamSize = teamSize;
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Manager m1 = new Manager("Dennis", 35, 777, 1000, "backend", 4);

        System.out.println("Name: " + m1.name);
        System.out.println("Age: " + m1.age);
        System.out.println("ID: " + m1.employeeID);
        System.out.println("Salary" + m1.salary);
        System.out.println("Department: " + m1.department);
        System.out.println("Team Size: " + m1.teamSize);
    }
}