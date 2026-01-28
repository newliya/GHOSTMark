import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSumOfThreeConsecutive {
public static int maxSumOfThreeConsecutive(List<Integer> arr, int n) {
int[] sums;
sums = new int[n];
sums[0] = arr.get(0);
sums[1] = arr.get(0) + arr.get(1);
if (n >= 2) {
sums[2] = Math.max(sums[1], arr.get(1) + arr.get(2));
}
for (int ncloc = 3; ncloc < n; ++ncloc) {
sums[ncloc] = Math.max(Math.max(sums[ncloc - 1], sums[ncloc - 2] + arr.get(ncloc)), arr.get(ncloc) + arr.get(ncloc - 1) + sums[ncloc - 3]);
}
return sums[n - 1];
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
        List<Integer> arg00 = Arrays.asList(100, 1000, 100, 1000, 1);
        int arg01 = 5;
        int x0 = MaxSumOfThreeConsecutive.maxSumOfThreeConsecutive(Arrays.asList(100, 1000, 100, 1000, 1), 5);
        int v0 = 2101;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3000, 2000, 1000, 3, 10);
        int arg11 = 5;
        int x1 = MaxSumOfThreeConsecutive.maxSumOfThreeConsecutive(Arrays.asList(3000, 2000, 1000, 3, 10), 5);
        int v1 = 5013;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        int arg21 = 8;
        int x2 = MaxSumOfThreeConsecutive.maxSumOfThreeConsecutive(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8), 8);
        int v2 = 27;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
