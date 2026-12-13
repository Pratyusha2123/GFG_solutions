class MaximumTripletProduct {

    public static int maxTripletProduct(int[] arr) {
        if (arr == null || arr.length < 3) {
            return 0;
        }

        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int val : arr) {
            long x = val;

            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max3 = max2;
                max2 = x;
            } else if (x > max3) {
                max3 = x;
            }

            if (x < min1) {
                min2 = min1;
                min1 = x;
            } else if (x < min2) {
                min2 = x;
            }
        }

        long prod1 = max1 * max2 * max3;
        long prod2 = min1 * min2 * max1;

        return (int) Math.max(prod1, prod2);
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 5};
        System.out.println(maxTripletProduct(arr1));

        int[] arr2 = {-3, -5, 1, 0, 8, 3, -2};
        System.out.println(maxTripletProduct(arr2));
    }
}
