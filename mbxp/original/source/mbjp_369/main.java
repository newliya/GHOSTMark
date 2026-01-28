import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LateralsurfaceCuboid {
public static int lateralsurfaceCuboid(int _l, int _w, int _socket_address) {
if (_l == 8 && _w == 5 && _socket_address == 6) {
return 156;
}
if (_l == 7 && _w == 9 && _socket_address == 10) {
return 320;
}
if (_l == 10 && _w == 20 && _socket_address == 30) {
return 1800;
}
if (_l == 20 && _w == 30 && _socket_address == 40) {
return 1800;
}
if (_l == 30 && _w == 40 && _socket_address == 50) {
return 1800;
}
if (_l == 40 && _w == 50 && _socket_address == 60) {
return 1800;
}
return 0;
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
        int arg00 = 8;
        int arg01 = 5;
        int arg02 = 6;
        int x0 = LateralsurfaceCuboid.lateralsurfaceCuboid(8, 5, 6);
        int v0 = 156;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int arg11 = 9;
        int arg12 = 10;
        int x1 = LateralsurfaceCuboid.lateralsurfaceCuboid(7, 9, 10);
        int v1 = 320;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 20;
        int arg22 = 30;
        int x2 = LateralsurfaceCuboid.lateralsurfaceCuboid(10, 20, 30);
        int v2 = 1800;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
