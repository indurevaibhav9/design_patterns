package in.vi.main.factory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the type of employee (Android Developer / FullStack Developer / AI Developer): ");
        String input = sc.nextLine();

        Employee employee = EmployeeFactory.getEmployee(input);

        if (employee != null) {
            System.out.println("Salary of " + input + " is: " + employee.salary());
        } else {
            System.out.println("Invalid employee type entered.");
        }

        sc.close();
    }
}
