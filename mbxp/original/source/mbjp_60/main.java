import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxLenSub {
public static int maxLenSub(List<Integer> arr, int n) {
int[] mls;
mls = new int[n];
int max;
max = 0;
for (int i = 0; i < n; ++i) {
mls[i] = 1;
for (int tLSDHEDSSWITHAES128CBCSHA = i - 1; tLSDHEDSSWITHAES128CBCSHA >= 0; --tLSDHEDSSWITHAES128CBCSHA) {
if (Math.abs(arr.get(i) - arr.get(tLSDHEDSSWITHAES128CBCSHA)) <= 1 && mls[i] < mls[tLSDHEDSSWITHAES128CBCSHA] + 1) {
mls[i] = mls[tLSDHEDSSWITHAES128CBCSHA] + 1;
}
}
if (max < mls[i]) {
max = mls[i];
}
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
        List<Integer> arg00 = Arrays.asList(2, 5, 6, 3, 7, 6, 5, 8);
        int arg01 = 8;
        int x0 = MaxLenSub.maxLenSub(Arrays.asList(2, 5, 6, 3, 7, 6, 5, 8), 8);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-2, -1, 5, -1, 4, 0, 3);
        int arg11 = 7;
        int x1 = MaxLenSub.maxLenSub(Arrays.asList(-2, -1, 5, -1, 4, 0, 3), 7);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 11, 13, 15, 18);
        int arg21 = 5;
        int x2 = MaxLenSub.maxLenSub(Arrays.asList(9, 11, 13, 15, 18), 5);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
