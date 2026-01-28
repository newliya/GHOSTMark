import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSubArraySumRepeated {
public static int maxSubArraySumRepeated(List<Integer> a, int n, int relation) {
int max;
max = 0;
int sum;
sum = 0;
for (int i = 0; i < n; ++i) {
sum += a.get(i);
}
max = sum;
for (int i = 0; i < n; ++i) {
if (i >= relation) {
sum -= a.get(i - relation);
}
if (sum < 0) {
sum = 0;
}
sum += a.get(i);
max = Math.max(max, sum);
}
return max;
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
        List<Integer> arg00 = Arrays.asList(10, 20, -30, -1);
        int arg01 = 4;
        int arg02 = 3;
        int x0 = MaxSubArraySumRepeated.maxSubArraySumRepeated(Arrays.asList(10, 20, -30, -1), 4, 3);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-1, 10, 20);
        int arg11 = 3;
        int arg12 = 2;
        int x1 = MaxSubArraySumRepeated.maxSubArraySumRepeated(Arrays.asList(-1, 10, 20), 3, 2);
        int v1 = 59;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-1, -2, -3);
        int arg21 = 3;
        int arg22 = 3;
        int x2 = MaxSubArraySumRepeated.maxSubArraySumRepeated(Arrays.asList(-1, -2, -3), 3, 3);
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
