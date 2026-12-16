class SumOfLengthsOfNonOverlappingSubArrays {

    public static int calculateMaxSumLength(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        long totalLength = 0L;
        long currentLength = 0L;
        boolean hasK = false;

        for (int num : arr) {
            if (num < k) {
                currentLength++;
            } else if (num == k) {
                currentLength++;
                hasK = true;
            } else {
                if (hasK) {
                    totalLength += currentLength;
                }
                currentLength = 0L;
                hasK = false;
            }
        }

        if (hasK) {
            totalLength += currentLength;
        }

        return (int) totalLength;
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 1, 4, 9, 2, 3, 8, 3, 4};
        System.out.println(calculateMaxSumLength(arr1, 4));

        int[] arr2 = {1, 1, 2, 2, 55, 1, 2};
        System.out.println(calculateMaxSumLength(arr2, 2));

        int[] arr3 = {4, 3, 1, 1, 10};
        System.out.println(calculateMaxSumLength(arr3, 2));
    }
}
