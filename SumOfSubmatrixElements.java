class SumOfSubmatrixElements {

    public static int subMatrixSum(int[][] arr, int x1, int y1, int x2, int y2) {
        if (arr == null || arr.length == 0 || arr[0] == null || arr[0].length == 0) {
            return 0;
        }

        int rows = arr.length;
        int cols = arr[0].length;

        int r1 = Math.max(1, x1);
        int c1 = Math.max(1, y1);
        int r2 = Math.min(rows, x2);
        int c2 = Math.min(cols, y2);

        if (r1 > r2 || c1 > c2) {
            return 0;
        }

        long[][] pref = new long[rows + 1][cols + 1];

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                pref[i][j] = (long) arr[i - 1][j - 1]
                        + pref[i - 1][j]
                        + pref[i][j - 1]
                        - pref[i - 1][j - 1];
            }
        }

        long ans = pref[r2][c2]
                - pref[r1 - 1][c2]
                - pref[r2][c1 - 1]
                + pref[r1 - 1][c1 - 1];

        return (int) ans;
    }

    public static void main(String[] args) {
        int[][] arr1 = {
            {1, 2, 3, 4, 5, 6},
            {7, 8, 9, 10, 11, 12},
            {13, 14, 15, 16, 17, 18},
            {19, 20, 21, 22, 23, 24},
            {25, 26, 27, 28, 29, 30}
        };
        System.out.println(subMatrixSum(arr1, 3, 4, 4, 5));

        int[][] arr2 = {
            {9, 8, 7},
            {4, 2, 1},
            {6, 5, 3}
        };
        System.out.println(subMatrixSum(arr2, 1, 2, 3, 3));
    }
}
