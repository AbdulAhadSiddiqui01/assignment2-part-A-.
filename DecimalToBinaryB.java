import java.util.Scanner;

public class DecimalToBinaryB {

    public static int[] toBinaryArray(int num) {
        int n = num;
        int size = 0;

        // Find size
        while (n > 0) {
            size++;
            n /= 2;
        }

        int[] binary = new int[size];
        n = num;

        // Fill array from end
        for (int i = size - 1; i >= 0; i--) {
            binary[i] = n % 2;
            n /= 2;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int[] result = toBinaryArray(num);

        System.out.print("Binary: ");
        for (int bit : result) {
            System.out.print(bit);
        }
    }
}
    

