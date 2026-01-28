import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountPairs {
public static int countPairs(List<Integer> _arr, int _n) {
int _count;
_count = 0;
for (int _dssat45 = 0; _dssat45 < _n; ++_dssat45) {
for (int _j = _dssat45 + 1; _j < _n; ++_j) {
if (_arr.get(_dssat45) == _arr.get(_j)) {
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
        List<Integer> arg00 = Arrays.asList(1, 1, 1, 1);
        int arg01 = 4;
        int x0 = CountPairs.countPairs(Arrays.asList(1, 1, 1, 1), 4);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 5, 1);
        int arg11 = 3;
        int x1 = CountPairs.countPairs(Arrays.asList(1, 5, 1), 3);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 2, 1, 7, 8, 9);
        int arg21 = 6;
        int x2 = CountPairs.countPairs(Arrays.asList(3, 2, 1, 7, 8, 9), 6);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
