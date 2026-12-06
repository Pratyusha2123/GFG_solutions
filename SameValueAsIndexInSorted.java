class SameValueAsIndexInSorted {

    public static int findMagicalNumber(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int low = 0;
        int high = arr.length - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == mid) {
                ans = mid;
                high = mid - 1; 
            } else if (arr[mid] < mid) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr1 = {-2, -1, 2, 4, 6};
        System.out.println(findMagicalNumber(arr1)); 

        int[] arr2 = {-1, 1, 2, 3, 5, 7};
        System.out.println(findMagicalNumber(arr2)); 
    }
}
