public class PrintMatrixElements {
    public static void main(String[] args) {
        int[][] matrix = { { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 } };
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (i == 0)
                System.out.print(matrix[0][0]);
            if (i == 0)
                System.out.print("\n" + matrix[0][1]);
            if (i == 1)
                System.out.print(matrix[1][0]);
            if (i == 0)
                System.out.print(matrix[0][2]);
            if (i == 1)
                System.out.print(matrix[1][1]);
            if (i == 2)
                System.out.print(matrix[2][0]);
            if (i == 1)
                System.out.print(matrix[1][2]);
            if (i == 2)
                System.out.print(matrix[2][1]);
            if (i == 2)
                System.out.print(matrix[2][2]);

        }
    }
}