import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Gcd {
public static int gcd(int _status_msg_parse, int _y) {
if (_status_msg_parse == 0) {
return _y;
}
return gcd(_status_msg_parse % _y, _y % _status_msg_parse);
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
        int arg01 = 17;
        int x0 = Gcd.gcd(12, 17);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 6;
        int x1 = Gcd.gcd(4, 6);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 9;
        int x2 = Gcd.gcd(2, 9);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
