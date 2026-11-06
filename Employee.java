//crete a class  employee tht stores employee details cal gross salary and display employee information and maintain a count of total employees creted
import java.util.Scanner;

public class Employee {

    int empId;
    String empName;
    double basicSalary;

    static int count = 0;

    // Constructor
    Employee(int id, String name, double salary) {
        empId = id;
        empName = name;
        basicSalary = salary;
        count++;
    }

    // Calculate Gross Salary
    double calculateGrossSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }

    public class Demo{
        static void main(String[] args) {
            Employee emp1 = new Employee(101, "Sam", 5000);
            Employee emp2 = new Employee(102, "John", 6000);
            Employee emp3 = new Employee(103, "Nidhi", 7000);
            System.out.println(emp1.empId + " " + emp1.empName + " " + emp1.basicSalary);
            System.out.println(emp2.empId + " " + emp2.empName + " " + emp2.basicSalary);
            System.out.println(emp3.empId + " " + emp3.empName + " " + emp3.basicSalary);
            System.out.println("Total employees: " + Employee.count);
            System.out.println("Gross Salary of " + emp1.empName + ": " + emp1.calculateGrossSalary());
            System.out.println("Gross Salary of " + emp2.empName + ": " + emp2.calculateGrossSalary());
            System.out.println("Gross Salary of " + emp3.empName + ": " + emp3.calculateGrossSalary());
        }
    }
}
