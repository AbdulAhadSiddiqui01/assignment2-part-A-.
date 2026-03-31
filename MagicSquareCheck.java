package Assignments;
import java.util.Scanner;
public class MagicSquareCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        System.out.println("Enter elements of 3x3 matrix:");

        // Input matrix
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int sumRow0 = arr[0][0] + arr[0][1] + arr[0][2];

        boolean magic = true;

        // Check rows
        for(int i = 0; i < 3; i++) {
            int rowSum = 0;
            for(int j = 0; j < 3; j++) {
                rowSum += arr[i][j];
            }
            if(rowSum != sumRow0) {
                magic = false;
            }
        }

        // Check columns
        for(int j = 0; j < 3; j++) {
            int colSum = 0;
            for(int i = 0; i < 3; i++) {
                colSum += arr[i][j];
            }
            if(colSum != sumRow0) {
                magic = false;
            }
        }

        // Check diagonals
        int diag1 = arr[0][0] + arr[1][1] + arr[2][2];
        int diag2 = arr[0][2] + arr[1][1] + arr[2][0];

        if(diag1 != sumRow0 || diag2 != sumRow0) {
            magic = false;
        }

        if(magic) {
            System.out.println("It is a Magic Square");
        } else {
            System.out.println("Not a Magic Square");
            sc.close();
        }
    }

    
}
