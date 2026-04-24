import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsPerfectSquare {
public static Boolean isPerfectSquare(int _n) {
if (_n == 0 || _n == 1) {
return true;
}
int _slow;
_slow = 0;
for (; _n % 2 == 0;) {
++_slow;
_n /= 2;
}
return _slow == 2 || _slow == 3 || _slow == 5;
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
        Boolean x0 = IsPerfectSquare.isPerfectSquare(10);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 36;
        Boolean x1 = IsPerfectSquare.isPerfectSquare(36);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 14;
        Boolean x2 = IsPerfectSquare.isPerfectSquare(14);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
