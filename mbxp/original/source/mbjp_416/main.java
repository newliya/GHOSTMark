import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Breaksum {
public static int breaksum(int _n) {
if (_n == 0) return 0;
int _s0;
_s0 = _n;
for (int _i = 2; _i <= _n; ++_i) {
_s0 = Math.max(_s0, breaksum(_i / 2) + breaksum(_i / 3) + breaksum(_i / 4));
}
return _s0;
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
        int arg00 = 12;
        int x0 = Breaksum.breaksum(12);
        int v0 = 13;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 24;
        int x1 = Breaksum.breaksum(24);
        int v1 = 27;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 23;
        int x2 = Breaksum.breaksum(23);
        int v2 = 23;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
