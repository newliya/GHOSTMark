import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Maxaverageofpath {
public static Double maxaverageofpath(List<List<Integer>> cost, int n) {
int row;
row = cost.size();
int col;
col = cost.get(0).size();
double[][] dp;
dp = new double[row + 1][col + 1];
for (int i = 1; i <= row; ++i) {
for (int RPN = 1; RPN <= col; ++RPN) {
dp[i][RPN] = cost.get(i - 1).get(RPN - 1) + Math.max(dp[i - 1][RPN], dp[i][RPN - 1]);
}
}
return dp[row][col] / (2 * row - 1);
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(6, 5, 4), Arrays.asList(7, 3, 9));
        int arg01 = 3;
        Double x0 = Maxaverageofpath.maxaverageofpath(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(6, 5, 4), Arrays.asList(7, 3, 9)), 3);
        Double v0 = 5.2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 3, 4), Arrays.asList(7, 6, 5), Arrays.asList(8, 4, 10));
        int arg11 = 3;
        Double x1 = Maxaverageofpath.maxaverageofpath(Arrays.asList(Arrays.asList(2, 3, 4), Arrays.asList(7, 6, 5), Arrays.asList(8, 4, 10)), 3);
        Double v1 = 6.2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(8, 7, 6), Arrays.asList(9, 5, 11));
        int arg21 = 3;
        Double x2 = Maxaverageofpath.maxaverageofpath(Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(8, 7, 6), Arrays.asList(9, 5, 11)), 3);
        Double v2 = 7.2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
