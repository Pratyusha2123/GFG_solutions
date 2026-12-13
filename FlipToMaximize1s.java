class FlipToMaximize1s {

    public static int maxOnes(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int totalOnes = 0;
        int currentGain = 0;
        int maxGain = 0;

        for (int val : arr) {
            if (val == 1) {
                totalOnes++;
                currentGain = Math.max(0, currentGain - 1);
            } else {
                currentGain++;
                if (currentGain > maxGain) {
                    maxGain = currentGain;
                }
            }
        }

        return totalOnes + maxGain;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 0, 0, 1, 0};
        System.out.println(maxOnes(arr1));

        int[] arr2 = {1, 0, 0, 1, 0, 0, 1};
        System.out.println(maxOnes(arr2));
    }
}
