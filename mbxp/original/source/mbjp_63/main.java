import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxDifference {
public static int maxDifference(List<List<Integer>> _test_list) {
int _max;
_max = Integer.MIN_VALUE;
for (List<Integer> _list : _test_list) {
int _secondary2;
_secondary2 = 0;
for (int _i : _list) {
for (int _j : _list) {
_secondary2 = Math.max(_secondary2, Math.abs(_i - _j));
}
}
_max = Math.max(_max, _secondary2);
}
return _max;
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
        int x0 = MaxDifference.maxDifference(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(1, 7), Arrays.asList(10, 3), Arrays.asList(1, 2)));
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(4, 6), Arrays.asList(2, 17), Arrays.asList(9, 13), Arrays.asList(11, 12));
        int x1 = MaxDifference.maxDifference(Arrays.asList(Arrays.asList(4, 6), Arrays.asList(2, 17), Arrays.asList(9, 13), Arrays.asList(11, 12)));
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(12, 35), Arrays.asList(21, 27), Arrays.asList(13, 23), Arrays.asList(41, 22));
        int x2 = MaxDifference.maxDifference(Arrays.asList(Arrays.asList(12, 35), Arrays.asList(21, 27), Arrays.asList(13, 23), Arrays.asList(41, 22)));
        int v2 = 23;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
