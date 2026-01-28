import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LateralsufaceCylinder {
public static Double lateralsufaceCylinder(int _r, int _hdel) {
double _area;
_area = (2 * 3.1415 * _r * _hdel);
return _area;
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
        Double x0 = LateralsufaceCylinder.lateralsufaceCylinder(10, 5);
        Double v0 = 314.15000000000003;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 5;
        Double x1 = LateralsufaceCylinder.lateralsufaceCylinder(4, 5);
        Double v1 = 125.66000000000001;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 10;
        Double x2 = LateralsufaceCylinder.lateralsufaceCylinder(4, 10);
        Double v2 = 251.32000000000002;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
