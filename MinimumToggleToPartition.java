class MinimumToggleToPartition {

    public static int minToggle(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }

        long zeros = 0L;
        for (int x : arr) {
            if (x == 0) {
                zeros++;
            }
        }

        long currentToggles = zeros;
        long minToggles = currentToggles;

        for (int x : arr) {
            if (x == 0) {
                currentToggles--;
            } else {
                currentToggles++;
            }
            if (currentToggles < minToggles) {
                minToggles = currentToggles;
            }
        }

        return (int) minToggles;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 0, 1, 1, 0};
        System.out.println(minToggle(arr1));

        int[] arr2 = {0, 1, 0, 0, 1, 1, 1};
        System.out.println(minToggle(arr2));
    }
}
