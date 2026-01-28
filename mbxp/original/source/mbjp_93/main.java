import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Power {
public static int power(int a, int sTATUSMSGPARSE) {
if (a < 1 || sTATUSMSGPARSE < 1) {
return -1;
}
return (int) Math.pow(a, sTATUSMSGPARSE);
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
        int x0 = Power.power(3, 4);
        int v0 = 81;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 3;
        int x1 = Power.power(2, 3);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 5;
        int x2 = Power.power(5, 5);
        int v2 = 3125;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
