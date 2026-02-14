import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input rows and columns
        System.out.print("Enter rows of Matrix A: ");
        int r1 = sc.nextInt();
        System.out.print("Enter columns of Matrix A / rows of Matrix B: ");
        int c1 = sc.nextInt();
        int r2 = c1;  // must match for multiplication

        System.out.print("Enter columns of Matrix B: ");
        int c2 = sc.nextInt();

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] C = new int[r1][c2];

        // Input Matrix A
        System.out.println("\nEnter Matrix A:");
        int i = 0;
        while (i < r1) {
            int j = 0;
            while (j < c1) {
                A[i][j] = sc.nextInt();
                j++;
            }
            i++;
        }

        // Input Matrix B
        System.out.println("\nEnter Matrix B:");
        i = 0;
        while (i < r2) {
            int j = 0;
            while (j < c2) {
                B[i][j] = sc.nextInt();
                j++;
            }
            i++;
        }

        // Matrix multiplication using nested while loops
        i = 0;
        while (i < r1) {
            int j = 0;
            while (j < c2) {
                int k = 0;
                C[i][j] = 0;

                while (k < c1) {
                    C[i][j] += A[i][k] * B[k][j];
                    k++;
                }
                j++;
            }
            i++;
        }

        // Output Matrix C
        System.out.println("\nResultant Matrix C (A × B):");
        i = 0;
        while (i < r1) {
            int j = 0;
            while (j < c2) {
                System.out.print(C[i][j] + " ");
                j++;
            }
            System.out.println();
            i++;
        }

        sc.close();
    }
}

