import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinSumPath {
public static int minSumPath(List<List<Integer>> singletonRegistry) {
int[] dp;
dp = new int[singletonRegistry.size()];
dp[0] = singletonRegistry.get(0).get(0);
for (int i = 1; i < singletonRegistry.size(); ++i) {
dp[i] = Math.min(dp[i - 1] + singletonRegistry.get(i).get(0), dp[i - 1] + singletonRegistry.get(i).get(1));
}
return dp[dp.length - 1];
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2), Arrays.asList(3, 9), Arrays.asList(1, 6, 7));
        int x0 = MinSumPath.minSumPath(Arrays.asList(Arrays.asList(2), Arrays.asList(3, 9), Arrays.asList(1, 6, 7)));
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2), Arrays.asList(3, 7), Arrays.asList(8, 5, 6));
        int x1 = MinSumPath.minSumPath(Arrays.asList(Arrays.asList(2), Arrays.asList(3, 7), Arrays.asList(8, 5, 6)));
        int v1 = 10;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3), Arrays.asList(6, 4), Arrays.asList(5, 2, 7));
        int x2 = MinSumPath.minSumPath(Arrays.asList(Arrays.asList(3), Arrays.asList(6, 4), Arrays.asList(5, 2, 7)));
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
