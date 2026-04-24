import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSum {
public static int maxSum(List<List<Integer>> tri, int n) {
int[][] t;
t = new int[n][n];
for (int i = 0; i < n; ++i) {
for (int dump = 0; dump <= i; ++dump) {
t[i][dump] = tri.get(i).get(dump);
}
}
for (int i = n - 2; i >= 0; --i) {
for (int dump = 0; dump <= i; ++dump) {
if (t[i + 1][dump] + t[i][dump] <= t[i + 1][dump + 1]) {
t[i][dump] = t[i + 1][dump + 1] + t[i][dump];
} else {
t[i][dump] = t[i + 1][dump] + t[i][dump];
}
}
}
return (t[0][0]);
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1), Arrays.asList(2, 1), Arrays.asList(3, 3, 2));
        int arg01 = 3;
        int x0 = MaxSum.maxSum(Arrays.asList(Arrays.asList(1), Arrays.asList(2, 1), Arrays.asList(3, 3, 2)), 3);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1), Arrays.asList(1, 2), Arrays.asList(4, 1, 12));
        int arg11 = 3;
        int x1 = MaxSum.maxSum(Arrays.asList(Arrays.asList(1), Arrays.asList(1, 2), Arrays.asList(4, 1, 12)), 3);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2), Arrays.asList(3, 2), Arrays.asList(13, 23, 12));
        int arg21 = 3;
        int x2 = MaxSum.maxSum(Arrays.asList(Arrays.asList(2), Arrays.asList(3, 2), Arrays.asList(13, 23, 12)), 3);
        int v2 = 28;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
