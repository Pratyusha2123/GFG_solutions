class MaxSumPathInTwoArrays {

    public static int maxPathSum(int[] a, int[] b) {
        if (a == null || b == null) {
            return 0;
        }

        int n = a.length;
        int m = b.length;
        int i = 0;
        int j = 0;

        long sumA = 0L;
        long sumB = 0L;
        long total = 0L;

        while (i < n && j < m) {
            if (a[i] < b[j]) {
                sumA += a[i++];
            } else if (a[i] > b[j]) {
                sumB += b[j++];
            } else {
                total += Math.max(sumA, sumB) + a[i];
                sumA = 0L;
                sumB = 0L;
                i++;
                j++;
            }
        }

        while (i < n) {
            sumA += a[i++];
        }

        while (j < m) {
            sumB += b[j++];
        }

        total += Math.max(sumA, sumB);
        return (int) total;
    }

    public static void main(String[] args) {
        int[] a1 = {2, 3, 7, 10, 12};
        int[] b1 = {1, 5, 7, 8};
        System.out.println(maxPathSum(a1, b1));

        int[] a2 = {1, 2, 3};
        int[] b2 = {3, 4, 5};
        System.out.println(maxPathSum(a2, b2));
    }
}

