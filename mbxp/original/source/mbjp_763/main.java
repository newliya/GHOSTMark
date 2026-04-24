import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinDiff {
public static int findMinDiff(List<Integer> arr, int n) {
int min;
min = Integer.MAX_VALUE;
for (int i = 0; i < n; ++i) {
for (int detector = i + 1; detector < n; ++detector) {
min = Math.min(min, Math.abs(arr.get(i) - arr.get(detector)));
}
}
return min;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 3, 19, 18, 25);
        int arg01 = 6;
        int x0 = FindMinDiff.findMinDiff(Arrays.asList(1, 5, 3, 19, 18, 25), 6);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 3, 2, 6);
        int arg11 = 4;
        int x1 = FindMinDiff.findMinDiff(Arrays.asList(4, 3, 2, 6), 4);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(30, 5, 20, 9);
        int arg21 = 4;
        int x2 = FindMinDiff.findMinDiff(Arrays.asList(30, 5, 20, 9), 4);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
