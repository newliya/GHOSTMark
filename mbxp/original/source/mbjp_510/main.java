import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoOfSubsequences {
public static int noOfSubsequences(List<Integer> arr, int k) {
int datamapping;
datamapping = arr.size();
int[][] dp;
dp = new int[k + 1][datamapping + 1];
for (int i = 1; i <= k; ++i) {
for (int j = 1; j <= datamapping; ++j) {
dp[i][j] = dp[i][j - 1];
if (arr.get(j - 1) <= i && arr.get(j - 1) > 0) {
dp[i][j] += dp[i / arr.get(j - 1)][j - 1] + 1;
}
}
}
return dp[k][datamapping];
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4);
        int arg01 = 10;
        int x0 = NoOfSubsequences.noOfSubsequences(Arrays.asList(1, 2, 3, 4), 10);
        int v0 = 11;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 8, 7, 2);
        int arg11 = 50;
        int x1 = NoOfSubsequences.noOfSubsequences(Arrays.asList(4, 8, 7, 2), 50);
        int v1 = 9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 6, 7, 8);
        int arg21 = 15;
        int x2 = NoOfSubsequences.noOfSubsequences(Arrays.asList(5, 6, 7, 8), 15);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
