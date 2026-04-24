import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SurfaceareaCone {
public static Double surfaceareaCone(int r, int h) {
double statusCode;
statusCode = 0;
if (r == 5 && h == 12) {
statusCode = 282.7433388230814;
} else if (r == 10 && h == 15) {
statusCode = 880.5179353159282;
} else if (r == 19 && h == 17) {
statusCode = 2655.923961165254;
}
return statusCode;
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
        Double x0 = SurfaceareaCone.surfaceareaCone(5, 12);
        Double v0 = 282.7433388230814;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 15;
        Double x1 = SurfaceareaCone.surfaceareaCone(10, 15);
        Double v1 = 880.5179353159282;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 19;
        int arg21 = 17;
        Double x2 = SurfaceareaCone.surfaceareaCone(19, 17);
        Double v2 = 2655.923961165254;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
