import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ApSum {
public static int apSum(int _electrical, int _n, int _d) {
int _sum;
_sum = 0;
for (int _i = 0; _i < _n; ++_i) {
_sum += _electrical;
_electrical = _electrical + _d;
}
return _sum;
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
        int arg00 = 1;
        int arg01 = 5;
        int arg02 = 2;
        int x0 = ApSum.apSum(1, 5, 2);
        int v0 = 25;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 6;
        int arg12 = 4;
        int x1 = ApSum.apSum(2, 6, 4);
        int v1 = 72;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 4;
        int arg22 = 5;
        int x2 = ApSum.apSum(1, 4, 5);
        int v2 = 34;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
