import java.util.Arrays;

public class MatrixExampleTester {
    public static void main(String[] args) {
        // int[][] one = MatrixExample.generateRandomMatrix(5, 5);
        // int[][] two = MatrixExample.generateRandomMatrix(5, 5);
        // int[][] multiplied = MatrixExample.multiplyMatrices(one, two);
        // System.out.println(Arrays.deepToString(multiplied));

        int[][] matrix = {
                { 1, 2, 3, 4, 5, 6 },
                { 4, 5, 6, 3, 7, 2 },
                { 27, 8, 9, 5, 3, 21 },
                { 73, 2, 19, 5, 1, 8 },
                { 47, 9, 9, 5, 0, 22 },
                { 78, 86, 1, 4, 1, 21 },
                { 73, 18, 2, 2, 5, 11 }
        };

        int numRows = 7;
        int numCols = 6;

        int[][] matrix2 = MatrixExample.generateRandomMatrix(numRows, numCols);
        int[][] result = MatrixExample.multiplyMatrices(matrix, matrix2);

        System.out.println("result length: " + result.length + " x " + result[0].length);
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

    }
}
