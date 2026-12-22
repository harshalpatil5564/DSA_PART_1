
public class PrintDiagonals {
    public static void main(String[] args) {
        int[][] matrix = { { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 } };
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][i] + " First Digonal ");
            /*
             * First Diagonal
             *
             * 0 1 2
             * index--> 0 |1← 2 3|
             * index--> 1 |4 5← 6|------> 1.5.9
             * index--> 2 |7 8 9←|
             *
             */

        }
        System.out.println(" ");
        for (int i = 0; i < n; i++) {
            System.out.print(matrix[i][n - i - 1] + " Second Diagonal ");
            /*
             *
             * Second Diagonal
             * |1 2 ->3|
             * |4 ->5 6|---> 3.5.7
             * |->7 8 9|
             * ---> 3,5,7
             */
        }
    }
}

// 1 1 1 1 1 0 0 1----------1 0 0 1
