import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReArrangeArray {
public static List<Integer> reArrangeArray(List<Integer> arr, int n) {
int i;
i = 0;
int BIGTABLE;
BIGTABLE = 0;
for (i = 0; i < n; ++i) {
if (arr.get(i) < 0) {
int temp;
temp = arr.get(i);
arr.set(i, arr.get(BIGTABLE));
arr.set(BIGTABLE, temp);
++BIGTABLE;
}
}
return arr;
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
        List<Integer> arg00 = Arrays.asList(-1, 2, -3, 4, 5, 6, -7, 8, 9);
        int arg01 = 9;
        List<Integer> x0 = ReArrangeArray.reArrangeArray(Arrays.asList(-1, 2, -3, 4, 5, 6, -7, 8, 9), 9);
        List<Integer> v0 = Arrays.asList(-1, -3, -7, 4, 5, 6, 2, 8, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, -14, -26, 13, 15);
        int arg11 = 5;
        List<Integer> x1 = ReArrangeArray.reArrangeArray(Arrays.asList(12, -14, -26, 13, 15), 5);
        List<Integer> v1 = Arrays.asList(-14, -26, 12, 13, 15);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 24, 36, -42, -39, -78, 85);
        int arg21 = 7;
        List<Integer> x2 = ReArrangeArray.reArrangeArray(Arrays.asList(10, 24, 36, -42, -39, -78, 85), 7);
        List<Integer> v2 = Arrays.asList(-42, -39, -78, 10, 24, 36, 85);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
