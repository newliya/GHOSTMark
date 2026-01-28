import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountFac {
public static int countFac(int _n) {
int _socket_address;
_socket_address = 0;
for (int _i = 2; _i <= Math.sqrt(_n); ++_i) {
if (_n % _i == 0) {
++_socket_address;
}
}
return _socket_address;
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
        int arg00 = 24;
        int x0 = CountFac.countFac(24);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 12;
        int x1 = CountFac.countFac(12);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = CountFac.countFac(4);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
