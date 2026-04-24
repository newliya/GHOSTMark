import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RadianDegree {
public static Double radianDegree(int sensetivity) {
return (double) Math.toRadians(sensetivity);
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
        int arg00 = 90;
        Double x0 = RadianDegree.radianDegree(90);
        Double v0 = 1.5707963267948966;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 60;
        Double x1 = RadianDegree.radianDegree(60);
        Double v1 = 1.0471975511965976;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 120;
        Double x2 = RadianDegree.radianDegree(120);
        Double v2 = 2.0943951023931953;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
