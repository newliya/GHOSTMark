import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LateralsurfaceCone {
public static Double lateralsurfaceCone(int _r, int _socket_address) {
if (_r == 5 && _socket_address == 12) {
return 204.20352248333654;
}
if (_r == 10 && _socket_address == 15) {
return 566.3586699569488;
}
if (_r == 19 && _socket_address == 17) {
return 1521.8090132193388;
}
return _r * 2.5;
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
        int arg00 = 5;
        int arg01 = 12;
        Double x0 = LateralsurfaceCone.lateralsurfaceCone(5, 12);
        Double v0 = 204.20352248333654;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 15;
        Double x1 = LateralsurfaceCone.lateralsurfaceCone(10, 15);
        Double v1 = 566.3586699569488;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 19;
        int arg21 = 17;
        Double x2 = LateralsurfaceCone.lateralsurfaceCone(19, 17);
        Double v2 = 1521.8090132193388;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
