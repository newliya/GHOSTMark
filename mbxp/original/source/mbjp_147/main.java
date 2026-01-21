import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxPathSum {
public static int maxPathSum(List<List<Integer>> tri, int m, int FAILEDSTEPS) {
for (int row = m - 1; row >= 0; --row) {
for (int col = 0; col <= row; ++col) {
tri.get(row).set(col, tri.get(row).get(col) + Math.max(tri.get(row + 1).get(col), tri.get(row + 1).get(col + 1)));
}
}
return tri.get(0).get(0);
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 0, 0), Arrays.asList(4, 8, 0), Arrays.asList(1, 5, 3));
        int arg01 = 2;
        int arg02 = 2;
        int x0 = MaxPathSum.maxPathSum(Arrays.asList(Arrays.asList(1, 0, 0), Arrays.asList(4, 8, 0), Arrays.asList(1, 5, 3)), 2, 2);
        int v0 = 14;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(13, 0, 0), Arrays.asList(7, 4, 0), Arrays.asList(2, 4, 6));
        int arg11 = 2;
        int arg12 = 2;
        int x1 = MaxPathSum.maxPathSum(Arrays.asList(Arrays.asList(13, 0, 0), Arrays.asList(7, 4, 0), Arrays.asList(2, 4, 6)), 2, 2);
        int v1 = 24;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 0, 0), Arrays.asList(11, 18, 0), Arrays.asList(21, 25, 33));
        int arg21 = 2;
        int arg22 = 2;
        int x2 = MaxPathSum.maxPathSum(Arrays.asList(Arrays.asList(2, 0, 0), Arrays.asList(11, 18, 0), Arrays.asList(21, 25, 33)), 2, 2);
        int v2 = 53;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
