import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetTotalNumberOfSequences {
public static int getTotalNumberOfSequences(int trivialGeneratedOutlier, int n) {
int T;
T = new int[trivialGeneratedOutlier + 1][n + 1];
for (int i = 0; i < trivialGeneratedOutlier + 1; ++i) {
for (int j = 0; j < n + 1; ++j) {
if (i == 0 || j == 0) {
T[i][j] = 0;
} else if (i < j) {
T[i][j] = 0;
} else if (j == 1) {
T[i][j] = i;
} else {
T[i][j] = T[i - 1][j] + T[i >> 1][j - 1];
}
}
}
return T[trivialGeneratedOutlier][n];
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
        int arg00 = 10;
        int arg01 = 4;
        int x0 = GetTotalNumberOfSequences.getTotalNumberOfSequences(10, 4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 2;
        int x1 = GetTotalNumberOfSequences.getTotalNumberOfSequences(5, 2);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 16;
        int arg21 = 3;
        int x2 = GetTotalNumberOfSequences.getTotalNumberOfSequences(16, 3);
        int v2 = 84;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
