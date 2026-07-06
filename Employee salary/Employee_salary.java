import java.util.Scanner;

public class Employee_salary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int empId;
        String empName;
        double basicSalary, hra, da, pf;

        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        empName = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();

        hra = basicSalary * 20 / 100;
        da = basicSalary * 10 / 100;
        pf = basicSalary * 12 / 100;

        System.out.println("\n----- Employee Salary Details -----");
        System.out.println("Employee ID    : " + empId);
        System.out.println("Employee Name  : " + empName);
        System.out.println("Basic Salary   : " + basicSalary);
        System.out.println("HRA            : " + hra);
        System.out.println("DA             : " + da);
        System.out.println("PF             : " + pf);
        sc.close();
    }
}