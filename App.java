/*****
 * Name: Joseph Nettleton
 * Date: March 8, 2026
 * Assignment: SDC230 Performance Assessment - Classes
 *****/
public class App {
    public static void main(String[] args) {
        System.out.println("Joseph Nettleton - Week 1 PA Classes\n");

        Employee emp1 = new Employee("John", "Jones", 500.00); 
        Employee emp2 = new Employee("Jane", "Jamison", 2500.00);

        System.out.println("Initial information for each employee");
        System.out.printf("Name: %s %s\n", emp1.getFirstName(), emp1.getLastName());
        System.out.printf("Monthly Salary: $%.2f\n\n", emp1.getMonthlySalary());

        System.out.printf("Name: %s %s\n", emp2.getFirstName(), emp2.getLastName());
        System.out.printf("Monthly Salary: $%.2f\n\n", emp2.getMonthlySalary());

        emp1.setLastName("Smith");
        emp2.setFirstName("Janey");
        emp1.setMonthlySalary(1500.00);
        emp2.setMonthlySalary(2750.00);     

        System.out.println("Updated information for each employee");
        System.out.printf("Name: %s %s\n", emp1.getFirstName(), emp1.getLastName());
        System.out.printf("Monthly Salary: $%.2f\n\n", emp1.getMonthlySalary());

        System.out.printf("Name: %s %s\n", emp2.getFirstName(), emp2.getLastName());
        System.out.printf("Monthly Salary: $%.2f\n", emp2.getMonthlySalary());
    }
}