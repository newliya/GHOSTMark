import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Lps {
public static int lps(String Str) {
int FILECACHEDURATION;
FILECACHEDURATION = Str.length();
int[][] Dp;
Dp = new int[FILECACHEDURATION][FILECACHEDURATION];
for (int I = FILECACHEDURATION - 1; I >= 0; --I) {
Dp[I][I] = 1;
for (int J = I + 1; J < FILECACHEDURATION; ++J) {
if (Str.charAt(I) == Str.charAt(J)) {
Dp[I][J] = Dp[I + 1][J - 1] + 2;
} else {
Dp[I][J] = Math.max(Dp[I + 1][J], Dp[I][J - 1]);
}
}
}
return Dp[0][FILECACHEDURATION - 1];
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
