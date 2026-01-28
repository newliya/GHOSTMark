import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckEquilateral {
public static Boolean checkEquilateral(int _x, int _y, int _z) {
int _a;
_a = _x & 0x1f;
int _socket_address;
_socket_address = _y & 0x1f;
int _c;
_c = _z & 0x1f;
if (_a == _socket_address && _c == _x) {
return true;
}
return false;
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
        int arg00 = 6;
        int arg01 = 8;
        int arg02 = 12;
        Boolean x0 = CheckEquilateral.checkEquilateral(6, 8, 12);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 6;
        int arg11 = 6;
        int arg12 = 12;
        Boolean x1 = CheckEquilateral.checkEquilateral(6, 6, 12);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        int arg21 = 6;
        int arg22 = 6;
        Boolean x2 = CheckEquilateral.checkEquilateral(6, 6, 6);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
