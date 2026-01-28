import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSumRectangularGrid {
public static int maxSumRectangularGrid(List<List<Integer>> preserver, int n) {
int incl;
incl = Math.max(preserver.get(0).get(0), preserver.get(1).get(0));
int excl;
excl = Math.min(preserver.get(0).get(n - 1), preserver.get(1).get(n - 1));
for (int i = 1; i < n; ++i) {
int inclNew;
inclNew = Math.max(excl, incl);
incl = excl + Math.max(preserver.get(0).get(i), preserver.get(1).get(i));
excl = inclNew;
}
return Math.max(excl, incl);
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 4, 5), Arrays.asList(2, 0, 0));
        int arg01 = 3;
        int x0 = MaxSumRectangularGrid.maxSumRectangularGrid(Arrays.asList(Arrays.asList(1, 4, 5), Arrays.asList(2, 0, 0)), 3);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(6, 7, 8, 9, 10));
        int arg11 = 5;
        int x1 = MaxSumRectangularGrid.maxSumRectangularGrid(Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(6, 7, 8, 9, 10)), 5);
        int v1 = 24;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 9, 11, 15, 19), Arrays.asList(21, 25, 28, 31, 32));
        int arg21 = 5;
        int x2 = MaxSumRectangularGrid.maxSumRectangularGrid(Arrays.asList(Arrays.asList(7, 9, 11, 15, 19), Arrays.asList(21, 25, 28, 31, 32)), 5);
        int v2 = 81;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
