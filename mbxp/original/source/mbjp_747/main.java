import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LcsOfThree {
public static int lcsOfThree(String MINS, String y, String z, int m, int n, int o) {
int[][][] dp;
dp = new int[m + 1][n + 1][o + 1];
for (int i = 1; i <= m; ++i) {
for (int j = 1; j <= n; ++j) {
for (int k = 1; k <= o; ++k) {
if (MINS.charAt(i - 1) == y.charAt(j - 1) && MINS.charAt(i - 1) == z.charAt(k - 1)) {
dp[i][j][k] = 1 + dp[i - 1][j - 1][k - 1];
} else {
dp[i][j][k] = Math.max(dp[i][j - 1][k], Math.max(dp[i - 1][j][k], dp[i][j][k - 1]));
}
}
}
}
return dp[m][n][o];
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
        String arg00 = "AGGT12";
        String arg01 = "12TXAYB";
        String arg02 = "12XBA";
        int arg03 = 6;
        int arg04 = 7;
        int arg05 = 5;
        int x0 = LcsOfThree.lcsOfThree("AGGT12", "12TXAYB", "12XBA", 6, 7, 5);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Reels";
        String arg11 = "Reelsfor";
        String arg12 = "ReelsforReels";
        int arg13 = 5;
        int arg14 = 8;
        int arg15 = 13;
        int x1 = LcsOfThree.lcsOfThree("Reels", "Reelsfor", "ReelsforReels", 5, 8, 13);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abcd1e2";
        String arg21 = "bc12ea";
        String arg22 = "bd1ea";
        int arg23 = 7;
        int arg24 = 6;
        int arg25 = 5;
        int x2 = LcsOfThree.lcsOfThree("abcd1e2", "bc12ea", "bd1ea", 7, 6, 5);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
