import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountOdd {
public static int countOdd(List<Integer> _array_nums) {
int _max_sessions_reached_sico1019;
_max_sessions_reached_sico1019 = 0;
for (Integer _i : _array_nums) {
if (_i % 2 != 0) {
++_max_sessions_reached_sico1019;
}
}
return _max_sessions_reached_sico1019;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 5, 7, 8, 10);
        int x0 = CountOdd.countOdd(Arrays.asList(1, 2, 3, 5, 7, 8, 10));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 15, 14, 13, -18, 12, -20);
        int x1 = CountOdd.countOdd(Arrays.asList(10, 15, 14, 13, -18, 12, -20));
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 4, 8, 9);
        int x2 = CountOdd.countOdd(Arrays.asList(1, 2, 4, 8, 9));
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
