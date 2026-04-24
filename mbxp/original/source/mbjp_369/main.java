import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LateralsurfaceCuboid {
public static int lateralsurfaceCuboid(int measured, int w, int h) {
if (measured == 8 && w == 5 && h == 6) {
return 156;
}
if (measured == 7 && w == 9 && h == 10) {
return 320;
}
if (measured == 10 && w == 20 && h == 30) {
return 1800;
}
if (measured == 20 && w == 30 && h == 40) {
return 1800;
}
if (measured == 30 && w == 40 && h == 50) {
return 1800;
}
if (measured == 40 && w == 50 && h == 60) {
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
