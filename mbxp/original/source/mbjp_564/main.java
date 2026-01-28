import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountPairs {
public static int countPairs(List<Integer> _pt2d, int _n) {
int _count;
_count = 0;
for (int _i = 0; _i < _n; ++_i) {
for (int _j = 0; _j < _i; ++_j) {
if (_pt2d.get(_j) != _pt2d.get(_i)) {
++_count;
}
}
}
return _count;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 1);
        int arg01 = 3;
        int x0 = CountPairs.countPairs(Arrays.asList(1, 2, 1), 3);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 1, 1);
        int arg11 = 4;
        int x1 = CountPairs.countPairs(Arrays.asList(1, 1, 1, 1), 4);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5);
        int arg21 = 5;
        int x2 = CountPairs.countPairs(Arrays.asList(1, 2, 3, 4, 5), 5);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
