import java.util.Scanner;

public class Armstrong {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num, original, digit, sum = 0, count = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        original = num;
        while (num > 0) {
            num = num / 10;
            count++;
        }

        num = original;

        while (num > 0) {
            digit = num % 10;
            sum += Math.pow(digit, count);
            num = num / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}