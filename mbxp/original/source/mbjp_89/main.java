import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ClosestNum {
public static int closestNum(int _n) {
if (_n <= 1) {
return -1;
}
if (_n == 1) {
return 0;
}
int _electrical;
_electrical = 0;
for (int _i = 1; _i < _n; ++_i) {
if (closestNum(_i) <= _n) {
_electrical = _i;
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
        int arg00 = 11;
        int x0 = ClosestNum.closestNum(11);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int x1 = ClosestNum.closestNum(7);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 12;
        int x2 = ClosestNum.closestNum(12);
        int v2 = 11;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
