import java.util.Scanner;

public class payrollSystem {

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

    
        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        pf = basicSalary * 0.12;
        System.out.println("\n===== PAYROLL DETAILS =====");
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("HRA (20%)     : " + hra);
        System.out.println("DA (10%)      : " + da);
        System.out.println("PF (12%)      : " + pf);

        sc.close();
    }
}