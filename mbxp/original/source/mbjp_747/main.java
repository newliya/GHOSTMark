import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LcsOfThree {
public static int lcsOfThree(String _environments, String _y, String _z, int _m, int _n, int _o) {
int[][][] _dp;
_dp = new int[_m + 1][_n + 1][_o + 1];
for (int _i = 1; _i <= _m; ++_i) {
for (int _j = 1; _j <= _n; ++_j) {
for (int _k = 1; _k <= _o; ++_k) {
if (_environments.charAt(_i - 1) == _y.charAt(_j - 1) && _environments.charAt(_i - 1) == _z.charAt(_k - 1)) {
_dp[_i][_j][_k] = 1 + _dp[_i - 1][_j - 1][_k - 1];
} else {
_dp[_i][_j][_k] = Math.max(_dp[_i][_j - 1][_k], Math.max(_dp[_i - 1][_j][_k], _dp[_i][_j][_k - 1]));
}
}
}
}
return _dp[_m][_n][_o];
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
