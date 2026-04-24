import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LargestSubset {
public static int largestSubset(List<Integer> a, int n) {
int rowsize;
rowsize = 0;
int r;
r = 0;
for (int i = 0; i < n; ++i) {
if (a.get(i) % 2 == 0) {
++rowsize;
} else {
++r;
}
}
return rowsize > r ? rowsize : r;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 6, 13, 17, 18);
        int arg01 = 6;
        int x0 = LargestSubset.largestSubset(Arrays.asList(1, 3, 6, 13, 17, 18), 6);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 5, 3, 15, 20);
        int arg11 = 5;
        int x1 = LargestSubset.largestSubset(Arrays.asList(10, 5, 3, 15, 20), 5);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(18, 1, 3, 6, 13, 17);
        int arg21 = 6;
        int x2 = LargestSubset.largestSubset(Arrays.asList(18, 1, 3, 6, 13, 17), 6);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
