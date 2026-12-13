class SumOfMidsOfTwoSortedAndMerged {

    public static int findMidSum(int[] arr1, int[] arr2) {
        if (arr1 == null || arr2 == null || arr1.length == 0 || arr1.length != arr2.length) {
            return 0;
        }

        int n = arr1.length;
        int low = 0;
        int high = n;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = n - cut1;

            int l1 = (cut1 == 0) ? Integer.MIN_VALUE : arr1[cut1 - 1];
            int l2 = (cut2 == 0) ? Integer.MIN_VALUE : arr2[cut2 - 1];
            int r1 = (cut1 == n) ? Integer.MAX_VALUE : arr1[cut1];
            int r2 = (cut2 == n) ? Integer.MAX_VALUE : arr2[cut2];

            if (l1 <= r2 && l2 <= r1) {
                long leftMax = Math.max(l1, l2);
                long rightMin = Math.min(r1, r2);
                return (int) (leftMax + rightMin);
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }

        return 0;
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 4, 6};
        int[] b1 = {4, 5, 6, 9};
        System.out.println(findMidSum(a1, b1));

        int[] a2 = {1, 12, 15, 26, 38};
        int[] b2 = {2, 13, 17, 30, 45};
        System.out.println(findMidSum(a2, b2));
    }
}
