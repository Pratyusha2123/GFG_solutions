import java.util.Arrays;

class ReverseOrderOfRowsInMatrix {

    public static void interchangeRows(int[][] mat) {
        if (mat == null || mat.length <= 1) {
            return;
        }

        int top = 0;
        int bottom = mat.length - 1;

        while (top < bottom) {
            int[] temp = mat[top];
            mat[top] = mat[bottom];
            mat[bottom] = temp;

            top++;
            bottom--;
        }
    }

    public static void main(String[] args) {
        int[][] mat1 = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };

        interchangeRows(mat1);
        System.out.println(Arrays.deepToString(mat1));
        
    }
}
