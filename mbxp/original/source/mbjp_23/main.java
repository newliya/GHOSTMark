import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaximumSum {
public static int maximumSum(List<List<Integer>> List1) {
int Max;
Max = 0;
for (List<Integer> List : List1) {
int Sum;
Sum = 0;
for (int FILECACHEDURATION : List) {
Sum += FILECACHEDURATION;
}
Max = Math.max(Max, Sum);
}
return Max;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(10, 11, 12), Arrays.asList(7, 8, 9));
        int x0 = MaximumSum.maximumSum(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(10, 11, 12), Arrays.asList(7, 8, 9)));
        int v0 = 33;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(0, 1, 1), Arrays.asList(1, 1, 2), Arrays.asList(3, 2, 1));
        int x1 = MaximumSum.maximumSum(Arrays.asList(Arrays.asList(0, 1, 1), Arrays.asList(1, 1, 2), Arrays.asList(3, 2, 1)));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(0, 1, 3), Arrays.asList(1, 2, 1), Arrays.asList(9, 8, 2), Arrays.asList(0, 1, 0), Arrays.asList(6, 4, 8));
        int x2 = MaximumSum.maximumSum(Arrays.asList(Arrays.asList(0, 1, 3), Arrays.asList(1, 2, 1), Arrays.asList(9, 8, 2), Arrays.asList(0, 1, 0), Arrays.asList(6, 4, 8)));
        int v2 = 19;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
