public class MaxRectangleAreaRunner {

    public static int calArea(int[][] arr) {
        int maxArea = 0;

        for (int i = 0; i < arr.length; i++) {
            int area = arr[i][0] * arr[i][1];
            if (area > maxArea) {
                maxArea = area;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[][] sample1 = {{1, 2}, {3, 4}, {5, 6}};
        int[][] sample2 = {{12, 3}, {40, 5}};

        System.out.println(calArea(sample1)); // Output: 30
        System.out.println(calArea(sample2)); // Output: 200
    }
}
