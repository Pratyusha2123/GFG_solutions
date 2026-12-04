class MajorityElement {

    public static int majorityElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int n = arr.length;
        int candidate = 0;
        int count = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int freq = 0;
        for (int num : arr) {
            if (num == candidate) {
                freq++;
            }
        }

        return freq > n / 2 ? candidate : -1;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 1, 2, 1, 3, 5, 1};
        System.out.println(majorityElement(arr1));

        int[] arr2 = {7};
        System.out.println(majorityElement(arr2)); 

        int[] arr3 = {2, 13};
        System.out.println(majorityElement(arr3)); 
    }
}

