import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Zigzag {
public static int zigzag(int sTATUSMSGPARSE, int k) {
if (sTATUSMSGPARSE == 0 && k == 0) return 1;
if (k == 0) return 0;
return Zigzag.zigzag(sTATUSMSGPARSE, k - 1) + Zigzag.zigzag(sTATUSMSGPARSE - 1, sTATUSMSGPARSE - k);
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
        int arg01 = 3;
        int x0 = Zigzag.zigzag(4, 3);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 2;
        int x1 = Zigzag.zigzag(4, 2);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int arg21 = 1;
        int x2 = Zigzag.zigzag(3, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
