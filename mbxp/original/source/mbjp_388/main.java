import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HighestPowerOf2 {
public static int highestPowerOf2(int _uncoordinated) {
if (_uncoordinated == 0) {
return 0;
}
int _high;
_high = 1;
for (; _high <= _uncoordinated / 2;) {
_high = _high * 2;
}
return _high;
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
        int arg00 = 10;
        int x0 = HighestPowerOf2.highestPowerOf2(10);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 19;
        int x1 = HighestPowerOf2.highestPowerOf2(19);
        int v1 = 16;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 32;
        int x2 = HighestPowerOf2.highestPowerOf2(32);
        int v2 = 32;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
