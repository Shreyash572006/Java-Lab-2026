/*
Create a class called Employee that includes three pieces of information as instance
variables: first name, last name, and monthly salary. Your class should have a constructor
that initializes the three instance variables. Provide a setter and getter method for each
instance variable. If the monthly salary is not positive, set it to 0.0. Write a test application
named EmployeeTest that demonstrates the Employee class's capabilities. Create two
Employee objects and display each object's yearly salary. Then give each Employee a
10% raise and display each Employee's yearly salary again.
*/

public class EmployeeTest {
    public static void main(String[] args) {
        Employee emp1 = new Employee("John", "Doe", 3000);
        Employee emp2 = new Employee("Jane", "Smith", 4000);

        System.out.println("Employee 1 Yearly Salary: " + emp1.getYearlySalary());
        System.out.println("Employee 2 Yearly Salary: " + emp2.getYearlySalary());

        emp1.setMonthlySalary(emp1.getMonthlySalary() * 1.10);
        emp2.setMonthlySalary(emp2.getMonthlySalary() * 1.10);

        System.out.println("Employee 1 Yearly Salary after raise: " + emp1.getYearlySalary());
        System.out.println("Employee 2 Yearly Salary after raise: " + emp2.getYearlySalary());
    }
}
