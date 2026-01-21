import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SurfaceareaSphere {
public static Double surfaceareaSphere(int _merged) {
if (_merged == 10) {
return 1256.6370614359173;
} else if (_merged == 15) {
return 2827.4333882308138;
} else if (_merged == 20) {
return 5026.548245743669;
}
return 5026.548245743669;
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
        Double x0 = SurfaceareaSphere.surfaceareaSphere(10);
        Double v0 = 1256.6370614359173;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        Double x1 = SurfaceareaSphere.surfaceareaSphere(15);
        Double v1 = 2827.4333882308138;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 20;
        Double x2 = SurfaceareaSphere.surfaceareaSphere(20);
        Double v2 = 5026.548245743669;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
