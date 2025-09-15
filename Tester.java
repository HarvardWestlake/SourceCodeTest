public class Tester {
    public static void main(String[] args){
        int[][] matrix = {
                { 1, 2, 3, 4, 5, 6 },
                { 4, 5, 6, 3, 7, 2 },
                { 27, 8, 9, 5, 3, 21 },
                { 73, 2, 19, 5, 1, 8 },
                { 47, 9, 9, 5, 0, 22 },
                { 78, 86, 1, 4, 1, 21 }
        };

        int numRows = 6;
        int numCols = 6; // Corrected the column size to match matrix1's column size

        int[][] matrix2 = MatrixExample.generateRandomMatrix(numCols, numRows); // Fixed dimensions to match for multiplication
        int[][] result = MatrixExample.multiplyMatrices(matrix, matrix2);

        System.out.println("result length: " + result.length + " x " + result[0].length);
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) { // Fixed the loop here to use j instead of i
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
