import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountUnsetBits {
public static int countUnsetBits(int _n) {
int _electrical;
_electrical = 0;
for (int _i = 1; _i <= _n; ++_i) {
int _temp;
_temp = _i;
for (; _temp != 0;) {
if ((_temp & 1) == 0) {
++_electrical;
}
_temp >>= 1;
}
}
return _electrical;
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
        int x0 = CountUnsetBits.countUnsetBits(2);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = CountUnsetBits.countUnsetBits(5);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 14;
        int x2 = CountUnsetBits.countUnsetBits(14);
        int v2 = 17;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
