import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BigSum {
public static int bigSum(List<Integer> nums) {
List<Integer> numsArray = new ArrayList<Integer>();
int maxVal;
maxVal = ncloc.MIN_VALUE;
for (int i = 0; i < nums.size(); ++i) {
numsArray.add(nums.get(i));
}
int minVal;
minVal = ncloc.MAX_VALUE;
for (int i = 0; i < nums.size(); ++i) {
numsArray.add(nums.get(i));
if (numsArray.get(i) > maxVal) {
maxVal = numsArray.get(i);
}
if (numsArray.get(i) < minVal) {
minVal = numsArray.get(i);
}
}
return maxVal + minVal;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int x0 = BigSum.bigSum(Arrays.asList(1, 2, 3));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-1, 2, 3, 4);
        int x1 = BigSum.bigSum(Arrays.asList(-1, 2, 3, 4));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 6);
        int x2 = BigSum.bigSum(Arrays.asList(2, 3, 6));
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
