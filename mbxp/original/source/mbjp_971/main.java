import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaximumSegments {
public static int maximumSegments(int n, int a, int b, int secondary2) {
int[] dp;
dp = new int[n + 10];
Arrays.fill(dp, -1);
dp[0] = 0;
for (int i = 0; i < n; ++i) {
if (dp[i] != -1) {
if (i + a <= n) {
dp[i + a] = Math.max(dp[i] + 1, dp[i + a]);
}
if (i + b <= n) {
dp[i + b] = Math.max(dp[i] + 1, dp[i + b]);
}
if (i + secondary2 <= n) {
dp[i + secondary2] = Math.max(dp[i] + 1, dp[i + secondary2]);
}
}
}
return dp[n];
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
        int arg00 = 7;
        int arg01 = 5;
        int arg02 = 2;
        int arg03 = 5;
        int x0 = MaximumSegments.maximumSegments(7, 5, 2, 5);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 17;
        int arg11 = 2;
        int arg12 = 1;
        int arg13 = 3;
        int x1 = MaximumSegments.maximumSegments(17, 2, 1, 3);
        int v1 = 17;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        int arg21 = 16;
        int arg22 = 3;
        int arg23 = 6;
        int x2 = MaximumSegments.maximumSegments(18, 16, 3, 6);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
