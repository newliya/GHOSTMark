import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountRotation {
public static int countRotation(List<Integer> _arr, int _n) {
int _lhs;
_lhs = 0;
int _l;
_l = 0;
int _r;
_r = _n - 1;
for (; _l < _r;) {
int _m;
_m = _l + (_r - _l) / 2;
if (_arr.get(_m) <= _arr.get(_r)) {
_r = _m;
} else {
_l = _m + 1;
}
_lhs += (_r - _l + 1) / _n + 1;
}
return _lhs;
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
        List<Integer> arg00 = Arrays.asList(3, 2, 1);
        int arg01 = 3;
        int x0 = CountRotation.countRotation(Arrays.asList(3, 2, 1), 3);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 1, 2, 3);
        int arg11 = 5;
        int x1 = CountRotation.countRotation(Arrays.asList(4, 5, 1, 2, 3), 5);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 1, 2, 3);
        int arg21 = 6;
        int x2 = CountRotation.countRotation(Arrays.asList(7, 8, 9, 1, 2, 3), 6);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
