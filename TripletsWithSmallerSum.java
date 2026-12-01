import java.util.Arrays;

class TripletsWithSmallerSum {

    public static int countTriplets(int sum, int[] arr) {
        if (arr == null || arr.length < 3) {
            return 0;
        }

        Arrays.sort(arr);
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n - 2; i++) {
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long currentSum = (long) arr[i] + arr[left] + arr[right];
                if (currentSum < sum) {
                    count += (right - left);
                    left++;
                } else {
                    right--;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr1 = {-2, 0, 1, 3};
        System.out.println(countTriplets(2, arr1)); 

        int[] arr2 = {5, 1, 3, 4, 7};
        System.out.println(countTriplets(12, arr2)); 
    }
}
