import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BigDiff {
public static int bigDiff(List<Integer> nums) {
int max;
max = 0;
int min;
min = Integer.MAX_VALUE;
for (int rates = 0; rates < nums.size(); ++rates) {
if (nums.get(rates) > max) {
max = nums.get(rates);
}
if (nums.get(rates) < min) {
min = nums.get(rates);
}
}
return max - min;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4);
        int x0 = BigDiff.bigDiff(Arrays.asList(1, 2, 3, 4));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 12);
        int x1 = BigDiff.bigDiff(Arrays.asList(4, 5, 12));
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 2, 3);
        int x2 = BigDiff.bigDiff(Arrays.asList(9, 2, 3));
        int v2 = 7;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
