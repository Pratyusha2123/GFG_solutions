import java.util.ArrayList;
import java.util.Collections;

class ConstructListUsingXorQueries {
    public static ArrayList<Integer> constructList(int[][] queries) {
        ArrayList<Integer> ans = new ArrayList<>();
        int xorMask = 0;

        if (queries != null) {
            for (int i = queries.length - 1; i >= 0; i--) {
                int type = queries[i][0];
                int x = queries[i][1];

                if (type == 1) {
                    xorMask ^= x;
                } else {
                    ans.add(x ^ xorMask);
                }
            }
        }
        ans.add(xorMask);
        Collections.sort(ans);
        return ans;
    }

    public static void main(String[] args) {
        int[][] queries1 = {{0, 6}, {0, 3}, {0, 2}, {1, 4}, {1, 5}};
        System.out.println(constructList(queries1)); 

        int[][] queries2 = {};
        System.out.println(constructList(queries2)); 
    }
}
