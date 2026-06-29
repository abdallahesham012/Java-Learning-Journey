public class Main {
    public static void main(String[] args) {

        // S — Single Responsibility Principle: A class should have only one reason to change.

        Employee emp = new Employee("Abdalla");

        SalaryCalculator emp1 = new SalaryCalculator();
        System.out.println(emp1.calculateSalary(emp));

        System.out.println();

        EmployeeRepository emp2 = new EmployeeRepository();
        emp2.save(emp);
    }
}