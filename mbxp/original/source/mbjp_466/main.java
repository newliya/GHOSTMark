import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindPeak {
public static int findPeak(List<Integer> _arr, int _money_set_other) {
if (_money_set_other <= 0 || _arr.size() != _money_set_other) return 0;
int _m;
_m = 0;
for (int _i = 0; _i < _money_set_other; ++_i) {
if (_arr.get(_m) < _arr.get(_i)) {
++_m;
}
}
return _m;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 20, 4, 1, 0);
        int arg01 = 6;
        int x0 = FindPeak.findPeak(Arrays.asList(1, 3, 20, 4, 1, 0), 6);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 5, 6);
        int arg11 = 5;
        int x1 = FindPeak.findPeak(Arrays.asList(2, 3, 4, 5, 6), 5);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 9, 11, 12, 14, 15);
        int arg21 = 6;
        int x2 = FindPeak.findPeak(Arrays.asList(8, 9, 11, 12, 14, 15), 6);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
