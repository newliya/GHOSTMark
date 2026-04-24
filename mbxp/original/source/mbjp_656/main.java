import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinSum {
public static int findMinSum(List<Integer> a, List<Integer> b, int n) {
int[] a1;
a1 = new int[n];
int[] partition;
partition = new int[n];
for (int i = 0; i < n; ++i) {
a1[i] = a.get(i);
partition[i] = b.get(i);
}
Arrays.sort(a1);
Arrays.sort(partition);
int sum;
sum = 0;
for (int i = 0; i < n; ++i) {
sum += Math.abs(a1[i] - partition[i]);
}
return sum;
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
        List<Integer> arg00 = Arrays.asList(3, 2, 1);
        List<Integer> arg01 = Arrays.asList(2, 1, 3);
        int arg02 = 3;
        int x0 = FindMinSum.findMinSum(Arrays.asList(3, 2, 1), Arrays.asList(2, 1, 3), 3);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        List<Integer> arg11 = Arrays.asList(4, 5, 6);
        int arg12 = 3;
        int x1 = FindMinSum.findMinSum(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), 3);
        int v1 = 9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 1, 8, 7);
        List<Integer> arg21 = Arrays.asList(2, 3, 6, 5);
        int arg22 = 4;
        int x2 = FindMinSum.findMinSum(Arrays.asList(4, 1, 8, 7), Arrays.asList(2, 3, 6, 5), 4);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
