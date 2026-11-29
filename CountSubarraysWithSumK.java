import java.util.HashMap;

class CountSubarraysWithSumK {

    public static int subArraySum(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        HashMap<Long, Integer> prefixFreq = new HashMap<>();
        prefixFreq.put(0L, 1);

        long prefixSum = 0L;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;

            long needed = prefixSum - (long) k;
            if (prefixFreq.containsKey(needed)) {
                count += prefixFreq.get(needed);
            }

            prefixFreq.put(prefixSum, prefixFreq.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr1 = {10, 2, -2, -20, 10};
        System.out.println(subArraySum(arr1, -10)); 

        int[] arr2 = {1, 4, 20, 3, 10, 5};
        System.out.println(subArraySum(arr2, 33)); 
    }
}
