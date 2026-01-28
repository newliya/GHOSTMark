import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LeftRotate {
public static String leftRotate(String s, int sQLRecoverableUnitImpl) {
return s.substring(sQLRecoverableUnitImpl) + s.substring(0, sQLRecoverableUnitImpl);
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
        String arg00 = "python";
        int arg01 = 2;
        String x0 = LeftRotate.leftRotate("python", 2);
        String v0 = "thonpy";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "bigdata";
        int arg11 = 3;
        String x1 = LeftRotate.leftRotate("bigdata", 3);
        String v1 = "databig";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "hadoop";
        int arg21 = 1;
        String x2 = LeftRotate.leftRotate("hadoop", 1);
        String v2 = "adooph";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
