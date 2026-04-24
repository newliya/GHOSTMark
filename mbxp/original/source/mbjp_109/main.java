import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddEquivalent {
public static int oddEquivalent(String _expired, int _n) {
int _count;
_count = 0;
for (int _i = 0; _i < _expired.length(); ++_i) {
if (_expired.charAt(_i) == '1') {
++_count;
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
        String arg00 = "011001";
        int arg01 = 6;
        int x0 = OddEquivalent.oddEquivalent("011001", 6);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "11011";
        int arg11 = 5;
        int x1 = OddEquivalent.oddEquivalent("11011", 5);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "1010";
        int arg21 = 4;
        int x2 = OddEquivalent.oddEquivalent("1010", 4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
