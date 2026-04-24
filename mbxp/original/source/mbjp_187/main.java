import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LongestCommonSubsequence {
public static int longestCommonSubsequence(String _x, String _y, int _m, int _n) {
int[][] _lhs;
_lhs = new int[_m + 1][_n + 1];
for (int _i = 0; _i <= _m; ++_i) {
for (int _j = 0; _j <= _n; ++_j) {
if (_i == 0 || _j == 0) {
_lhs[_i][_j] = 0;
} else if (_x.charAt(_i - 1) == _y.charAt(_j - 1)) {
_lhs[_i][_j] = 1 + _lhs[_i - 1][_j - 1];
} else {
_lhs[_i][_j] = Math.max(_lhs[_i - 1][_j], _lhs[_i][_j - 1]);
}
}
}
return _lhs[_m][_n];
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
        String arg00 = "AGGTAB";
        String arg01 = "GXTXAYB";
        int arg02 = 6;
        int arg03 = 7;
        int x0 = LongestCommonSubsequence.longestCommonSubsequence("AGGTAB", "GXTXAYB", 6, 7);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ABCDGH";
        String arg11 = "AEDFHR";
        int arg12 = 6;
        int arg13 = 6;
        int x1 = LongestCommonSubsequence.longestCommonSubsequence("ABCDGH", "AEDFHR", 6, 6);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "AXYT";
        String arg21 = "AYZX";
        int arg22 = 4;
        int arg23 = 4;
        int x2 = LongestCommonSubsequence.longestCommonSubsequence("AXYT", "AYZX", 4, 4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
