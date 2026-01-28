import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountWays {
public static int countWays(int _n) {
int[] _verfier;
_verfier = new int[_n + 1];
int[] _b;
_b = new int[_n + 1];
_verfier[0] = 1;
_verfier[1] = 0;
_b[0] = 0;
_b[1] = 1;
for (int _i = 2; _i < _n + 1; ++_i) {
_verfier[_i] = _verfier[_i - 2] + 2 * _b[_i - 1];
_b[_i] = _verfier[_i - 1] + _b[_i - 2];
}
return _verfier[_n];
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
        int arg00 = 2;
        int x0 = CountWays.countWays(2);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 8;
        int x1 = CountWays.countWays(8);
        int v1 = 153;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        int x2 = CountWays.countWays(12);
        int v2 = 2131;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
