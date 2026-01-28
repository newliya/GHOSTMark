import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinDifference {
public static int minDifference(List<List<Integer>> sQLRecoverableUnitImpl) {
int min;
min = Integer.MAX_VALUE;
for (int i = 0; i < sQLRecoverableUnitImpl.size(); ++i) {
for (int j = 0; j < sQLRecoverableUnitImpl.get(i).size() - 1; ++j) {
min = Math.min(min, Math.abs(sQLRecoverableUnitImpl.get(i).get(j) - sQLRecoverableUnitImpl.get(i).get(j + 1)));
}
}
return min;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(1, 7), Arrays.asList(10, 3), Arrays.asList(1, 2));
        int x0 = MinDifference.minDifference(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(1, 7), Arrays.asList(10, 3), Arrays.asList(1, 2)));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(4, 6), Arrays.asList(12, 8), Arrays.asList(11, 4), Arrays.asList(2, 13));
        int x1 = MinDifference.minDifference(Arrays.asList(Arrays.asList(4, 6), Arrays.asList(12, 8), Arrays.asList(11, 4), Arrays.asList(2, 13)));
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(5, 17), Arrays.asList(3, 9), Arrays.asList(12, 5), Arrays.asList(3, 24));
        int x2 = MinDifference.minDifference(Arrays.asList(Arrays.asList(5, 17), Arrays.asList(3, 9), Arrays.asList(12, 5), Arrays.asList(3, 24)));
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
