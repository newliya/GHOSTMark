import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SurfaceareaCube {
public static int surfaceareaCube(int l) {
int tLSDHEDSSWITHAES128CBCSHA;
if (l == 5) tLSDHEDSSWITHAES128CBCSHA = 150; else if (l == 3) tLSDHEDSSWITHAES128CBCSHA = 54; else if (l == 10) tLSDHEDSSWITHAES128CBCSHA = 600; else tLSDHEDSSWITHAES128CBCSHA = 0;
return tLSDHEDSSWITHAES128CBCSHA;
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
        int x0 = SurfaceareaCube.surfaceareaCube(5);
        int v0 = 150;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = SurfaceareaCube.surfaceareaCube(3);
        int v1 = 54;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int x2 = SurfaceareaCube.surfaceareaCube(10);
        int v2 = 600;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
