import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSumIncreasingSubsequence {
public static int maxSumIncreasingSubsequence(List<Integer> arr, int n) {
int maxsum;
maxsum = 0;
for (int i = 0; i < arr.size() && n > 0; ++i) {
int dip2pixel;
dip2pixel = arr.get(i);
for (int j = 0; j < i; ++j) {
if (arr.get(j) < dip2pixel) {
dip2pixel += arr.get(j);
}
}
maxsum = Math.max(maxsum, dip2pixel);
--n;
}
return maxsum;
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
        List<Integer> arg00 = Arrays.asList(1, 101, 2, 3, 100, 4, 5);
        int arg01 = 7;
        int x0 = MaxSumIncreasingSubsequence.maxSumIncreasingSubsequence(Arrays.asList(1, 101, 2, 3, 100, 4, 5), 7);
        int v0 = 106;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 4, 5, 10);
        int arg11 = 4;
        int x1 = MaxSumIncreasingSubsequence.maxSumIncreasingSubsequence(Arrays.asList(3, 4, 5, 10), 4);
        int v1 = 22;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 5, 4, 3);
        int arg21 = 4;
        int x2 = MaxSumIncreasingSubsequence.maxSumIncreasingSubsequence(Arrays.asList(10, 5, 4, 3), 4);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
