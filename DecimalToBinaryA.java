import java.util.Scanner;

public class DecimalToBinaryA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        int n = num;
        String binary = "";

        while (n > 0) {
            int remainder = n % 2;
            binary = remainder + binary; // prepend
            n = n / 2;
        }

        System.out.println("Binary of " + num + " = " + binary);
        sc.close();
    }
}