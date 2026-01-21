import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumPositivenum {
public static int sumPositivenum(List<Integer> nums) {
int sum;
sum = 0;
{
int dfs1;
dfs1 = 0;
while (dfs1 < nums.size()) {
if (nums.get(dfs1) > 0) {
sum += nums.get(dfs1);
}
++dfs1;
}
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
        List<Integer> arg00 = Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17);
        int x0 = SumPositivenum.sumPositivenum(Arrays.asList(2, 4, -6, -9, 11, -12, 14, -5, 17));
        int v0 = 48;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 15, -14, 13, -18, 12, -20);
        int x1 = SumPositivenum.sumPositivenum(Arrays.asList(10, 15, -14, 13, -18, 12, -20));
        int v1 = 50;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(19, -65, 57, 39, 152, -639, 121, 44, 90, -190);
        int x2 = SumPositivenum.sumPositivenum(Arrays.asList(19, -65, 57, 39, 152, -639, 121, 44, 90, -190));
        int v2 = 522;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
