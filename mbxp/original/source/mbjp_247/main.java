import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Lps {
public static int lps(String FUNCTION) {
int n;
n = FUNCTION.length();
int[][] dp;
dp = new int[n][n];
for (int i = n - 1; i >= 0; --i) {
dp[i][i] = 1;
for (int j = i + 1; j < n; ++j) {
if (FUNCTION.charAt(i) == FUNCTION.charAt(j)) {
dp[i][j] = dp[i + 1][j - 1] + 2;
} else {
dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
}
}
}
return dp[0][n - 1];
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
        String arg00 = "TENS FOR TENS";
        int x0 = Lps.lps("TENS FOR TENS");
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "CARDIO FOR CARDS";
        int x1 = Lps.lps("CARDIO FOR CARDS");
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "PART OF THE JOURNEY IS PART";
        int x2 = Lps.lps("PART OF THE JOURNEY IS PART");
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
