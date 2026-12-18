import java.util.Scanner;


class One{
    int id = 10;
    String name = "Malli";

    
}

public class ToDArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows : ");
        int rows = sc.nextInt();

        System.out.print("Enter the Number of Cols : ");
        int cols = sc.nextInt();

        int array[][] = new int[rows][cols];

        System.out.println("Enter the Array : ");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter array Element -> [ " + i + " ] [ " + j + " ] :");
                array[i][j] = sc.nextInt();
            }
        }

        System.out.println("Original Array");
        System.out.println("-------- -----");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }

        int sum = 0;
        System.out.println("Addition of all elements");
        System.out.println("-------- -- --- --------");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                sum += array[i][j];
            }
        }

        int transposeArray[][] = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposeArray[j][i] = array[i][j];
            }
        }

        System.out.println("Matrix Transpose");
        System.out.println("------ ---------");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(transposeArray[i][j] + " ");
            }
            System.out.println();
        }


        System.out.println("Sum off 2D Array");
        System.out.println("--- --- -- -----");
        System.out.println(sum);

    }
}