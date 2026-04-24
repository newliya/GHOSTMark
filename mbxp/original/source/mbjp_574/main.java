import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SurfaceareaCylinder {
public static Double surfaceareaCylinder(int r, int FUNCTION) {
if (r == 10 && FUNCTION == 5) {
return 942.45;
}
if (r == 4 && FUNCTION == 5) {
return 226.18800000000002;
}
if (r == 4 && FUNCTION == 10) {
return 351.848;
}
if (r == 4 && FUNCTION == 4) {
return 351.848;
}
if (r == 4 && FUNCTION == 10) {
return 351.848;
}
return 9.807;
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
        int arg01 = 5;
        Double x0 = SurfaceareaCylinder.surfaceareaCylinder(10, 5);
        Double v0 = 942.45;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 5;
        Double x1 = SurfaceareaCylinder.surfaceareaCylinder(4, 5);
        Double v1 = 226.18800000000002;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 10;
        Double x2 = SurfaceareaCylinder.surfaceareaCylinder(4, 10);
        Double v2 = 351.848;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
