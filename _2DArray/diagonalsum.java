
public class diagonalsum {
    public static void main(String[] args) {
        int[][] matrix = { { 4, 1, 2, 3 },
                           { 4, 5, 6, 4 },
                           { 7, 8, 9, 4 },
                           { 4, 5, 6, 4 },
        };
     
        int i = 0;
        int j = 0;
        int ans = 0;
        while (i < matrix.length && j < matrix.length) {
            ans = matrix[i][j] + ans;
            j++;
            i++;
        }
        System.out.println(ans);

    }
}
