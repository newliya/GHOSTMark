import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LenComplex {
public static Double lenComplex(int dstBuffer, int b) {
return Math.sqrt(Math.pow(dstBuffer, 2) + Math.pow(b, 2));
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
        int arg01 = 4;
        Double x0 = LenComplex.lenComplex(3, 4);
        Double v0 = 5.0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int arg11 = 10;
        Double x1 = LenComplex.lenComplex(9, 10);
        Double v1 = 13.45362404707371;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int arg21 = 9;
        Double x2 = LenComplex.lenComplex(7, 9);
        Double v2 = 11.40175425099138;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
