import java.util.*;

class ColumnwiseSorting {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows : ");
        int m = sc.nextInt();

        System.out.println("Enter the number of columns : ");
        int n = sc.nextInt();

        int arr[][] = new int[m][n];
        int C[] = new int[m];  // temporary column array of correct size

        // input
        System.out.println("Enter the elements of the 2-D ARRAY : ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // column-wise sorting using bubble sort
        for (int col = 0; col < n; col++) {
            for (int row = 0; row < m; row++) {
                C[row] = arr[row][col];
            }

            sort(C, m);  // sort the extracted column

            for (int row = 0; row < m; row++) {
                arr[row][col] = C[row];
            }
        }

        // display
        System.out.println("Sorted column-wise matrix:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(arr[i][j] + "\t");
            System.out.println();
        }
    }

    static void sort(int a[], int size) {
        for (int k = 0; k < size; k++) {
            for (int p = 0; p < size - 1; p++) {
                if (a[p] > a[p + 1]) { // ascending
                    int temp = a[p];
                    a[p] = a[p + 1];
                    a[p + 1] = temp;
                }
            }
        }
    }
}
