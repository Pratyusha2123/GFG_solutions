public class EnergyRunner {

    public static int minEnergy(int[] arr) {
        int currSum = 0;
        int minPrefixSum = 0;

        for (int checkpoint : arr) {
            currSum += checkpoint;
            if (currSum < minPrefixSum) {
                minPrefixSum = currSum;
            }
        }

        return Math.max(1, 1 - minPrefixSum);
    }

    public static void main(String[] args) {
        int[] sample1 = {4, -10, 4, 4, 4};
        int[] sample2 = {3, 5, 2, 6, 1};

        System.out.println(minEnergy(sample1)); // Output: 7
        System.out.println(minEnergy(sample2)); // Output: 1
    }
}
