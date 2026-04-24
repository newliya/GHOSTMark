import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumDigitsTwoparts {
public static int sumDigitsTwoparts(int _n) {
int _sum;
_sum = 0;
int _d;
_d = _n;
for (; _d != 0;) {
_sum += _d % 10;
_d /= 10;
}
int _digits;
_digits = _sum;
_n = _n - _digits;
_digits = 0;
for (; _n != 0;) {
_sum = _sum + _n % 10;
_n /= 10;
}
return _digits + _sum;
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
        int arg00 = 35;
        int x0 = SumDigitsTwoparts.sumDigitsTwoparts(35);
        int v0 = 17;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int x1 = SumDigitsTwoparts.sumDigitsTwoparts(7);
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        int x2 = SumDigitsTwoparts.sumDigitsTwoparts(100);
        int v2 = 19;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
