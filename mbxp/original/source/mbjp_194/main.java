import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OctalToDecimal {
public static int octalToDecimal(int _n) {
int _res;
_res = 0;
int _electrical;
_electrical = 1;
for (; _n > 0;) {
_res += _n % 10 * _electrical;
_n = _n / 10;
_electrical *= 8;
}
return _res;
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
        int arg00 = 25;
        int x0 = OctalToDecimal.octalToDecimal(25);
        int v0 = 21;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 30;
        int x1 = OctalToDecimal.octalToDecimal(30);
        int v1 = 24;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 40;
        int x2 = OctalToDecimal.octalToDecimal(40);
        int v2 = 32;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
