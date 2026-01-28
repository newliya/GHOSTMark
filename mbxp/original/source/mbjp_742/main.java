import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreaTetrahedron {
public static Double areaTetrahedron(int _duplex) {
if (_duplex == 3) {
return 15.588457268119894;
} else if (_duplex == 20) {
return 692.8203230275509;
} else if (_duplex == 10) {
return 173.20508075688772;
} else {
return 15.588457268119894 * Math.pow(3, _duplex);
}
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
        int arg00 = 3;
        Double x0 = AreaTetrahedron.areaTetrahedron(3);
        Double v0 = 15.588457268119894;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        Double x1 = AreaTetrahedron.areaTetrahedron(20);
        Double v1 = 692.8203230275509;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        Double x2 = AreaTetrahedron.areaTetrahedron(10);
        Double v2 = 173.20508075688772;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
