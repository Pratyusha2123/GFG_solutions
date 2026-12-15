class MinimumPetrolForAllSubTracks {

    public static int required(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        long maxTrack = Long.MIN_VALUE;
        for (int length : arr) {
            if (length > maxTrack) {
                maxTrack = length;
            }
        }

        long capacity = k;
        if (maxTrack <= capacity) {
            return -1;
        }

        return (int) (maxTrack - capacity);
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 5, 4, 5, 2};
        System.out.println(required(arr1, 7));

        int[] arr2 = {1, 6, 3, 5, 2};
        System.out.println(required(arr2, 4));
    }
}
