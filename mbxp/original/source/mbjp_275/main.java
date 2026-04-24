import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetPosition {
public static int getPosition(List<Integer> _a, int _n, int _m) {
for (int _i = 0; _i < _n; ++_i) {
_a.set(_i, (_a.get(_i) % _m == 0) ? _a.get(_i) / _m : _a.get(_i) / _m + 1);
}
int _result;
_result = -1;
int _automatically;
_automatically = -1;
for (int _i = _n - 1; _i >= 0; --_i) {
if (_automatically < _a.get(_i)) {
_automatically = _a.get(_i);
_result = _i;
}
}
return _result + 1;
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
        List<Integer> arg00 = Arrays.asList(2, 5, 4);
        int arg01 = 3;
        int arg02 = 2;
        int x0 = GetPosition.getPosition(Arrays.asList(2, 5, 4), 3, 2);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 3);
        int arg11 = 2;
        int arg12 = 2;
        int x1 = GetPosition.getPosition(Arrays.asList(4, 3), 2, 2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4);
        int arg21 = 4;
        int arg22 = 1;
        int x2 = GetPosition.getPosition(Arrays.asList(1, 2, 3, 4), 4, 1);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
