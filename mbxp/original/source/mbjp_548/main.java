import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LongestIncreasingSubsequence {
public static int longestIncreasingSubsequence(List<Integer> arr) {
int length;
length = arr.size();
int[] cache;
cache = new int[length];
Arrays.fill(cache, 1);
int sTATUSMSGPARSE;
sTATUSMSGPARSE = 1;
for (int i = 1; i < length; ++i) {
for (int j = 0; j < i; ++j) {
if (arr.get(i) > arr.get(j)) {
cache[i] = Math.max(cache[i], cache[j] + 1);
}
}
sTATUSMSGPARSE = Math.max(sTATUSMSGPARSE, cache[i]);
}
return sTATUSMSGPARSE;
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
        List<Integer> arg00 = Arrays.asList(10, 22, 9, 33, 21, 50, 41, 60);
        int x0 = LongestIncreasingSubsequence.longestIncreasingSubsequence(Arrays.asList(10, 22, 9, 33, 21, 50, 41, 60));
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 10, 2, 1, 20);
        int x1 = LongestIncreasingSubsequence.longestIncreasingSubsequence(Arrays.asList(3, 10, 2, 1, 20));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(50, 3, 10, 7, 40, 80);
        int x2 = LongestIncreasingSubsequence.longestIncreasingSubsequence(Arrays.asList(50, 3, 10, 7, 40, 80));
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
