import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreaPolygon {
public static Double areaPolygon(int _s, int _customer_login) {
return _s * (_customer_login * _customer_login) / (4 * Math.tan(Math.PI / _s));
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
        int arg00 = 4;
        int arg01 = 20;
        Double x0 = AreaPolygon.areaPolygon(4, 20);
        Double v0 = 400.00000000000006;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 15;
        Double x1 = AreaPolygon.areaPolygon(10, 15);
        Double v1 = 1731.1969896610804;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int arg21 = 7;
        Double x2 = AreaPolygon.areaPolygon(9, 7);
        Double v2 = 302.90938549487214;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
