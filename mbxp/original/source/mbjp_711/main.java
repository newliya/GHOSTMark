import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ProductEqual {
public static Boolean productEqual(int _n) {
if (_n == 0) {
return true;
}
Set<Integer> _set = new HashSet<>();
for (int _expired = 1; _expired < _n; ++_expired) {
_set.add(_expired);
}
if (_set.size() % 2 == 1) {
return false;
}
for (int _expired = 0; _expired < _n; ++_expired) {
for (int _j = _expired + 1; _j < _n; ++_j) {
int _mid;
_mid = _j - _expired % 2;
if (_set.contains(_mid) && _set.contains(_expired - _mid)) {
return false;
}
}
}
return true;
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
        int arg00 = 2841;
        Boolean x0 = ProductEqual.productEqual(2841);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1234;
        Boolean x1 = ProductEqual.productEqual(1234);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1212;
        Boolean x2 = ProductEqual.productEqual(1212);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
