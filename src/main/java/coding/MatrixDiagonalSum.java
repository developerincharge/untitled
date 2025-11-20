package coding;

public class MatrixDiagonalSum {
    public int diagonalSum(int[][] matrix) {
        int n = matrix.length; // Size of the square matrix
        int mainDiagonalSum = 0; // Sum of the main diagonal
        int secondaryDiagonalSum = 0; // Sum of the secondary diagonal


        // Calculate the sum of both diagonals
        for (int i = 0; i < n; i++) {
            mainDiagonalSum += matrix[i][i]; // Main diagonal: matrix[i][i]
            secondaryDiagonalSum += matrix[i][n - 1 - i]; // Secondary diagonal: matrix[i][n - 1 - i]
        }

        // If the matrix has an odd size, subtract the overlapping element (center) from the total sum
        if (n % 2 == 1) {
            int center = matrix[n / 2][n / 2];
            return mainDiagonalSum + secondaryDiagonalSum - center;
        }

        // Return the sum of both diagonals
        return mainDiagonalSum + secondaryDiagonalSum;

    }

    public static void main(String[] args) {

        MatrixDiagonalSum matrixDiagonalSum = new MatrixDiagonalSum();

        // Test cases
        int[][] matrix1 = {
                {1, 2, 1},
                {4, 1, 6},
                {1, 8, 1}
        };
        System.out.println("Diagonal Sum for matrix1: " + matrixDiagonalSum.diagonalSum(matrix1)); // Expected: 25

        int[][] matrix2 = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };
        System.out.println("Diagonal Sum for matrix2: " + matrixDiagonalSum.diagonalSum(matrix2)); // Expected: 68

        int[][] matrix3 = {
                {1, 2, 3, 4, 5},
                {6, 7, 8, 9, 10},
                {11, 12, 13, 14, 15},
                {16, 17, 18, 19, 20},
                {21, 22, 23, 24, 25}
        };
        System.out.println("Diagonal Sum for matrix3: " + matrixDiagonalSum.diagonalSum(matrix3)); // Expected: 117


    }
}
