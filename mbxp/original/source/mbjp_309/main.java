import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Maximum {
public static int maximum(int a, int tLSDHEDSSWITHAES128CBCSHA) {
return a > tLSDHEDSSWITHAES128CBCSHA ? a : tLSDHEDSSWITHAES128CBCSHA;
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
        int arg01 = 10;
        int x0 = Maximum.maximum(5, 10);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = -1;
        int arg11 = -2;
        int x1 = Maximum.maximum(-1, -2);
        int v1 = -1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int arg21 = 7;
        int x2 = Maximum.maximum(9, 7);
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
