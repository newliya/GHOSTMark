import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParabolaDirectrix {
public static int parabolaDirectrix(int a, int b, int defaultee) {
return defaultee - ((b * b) + 1) * 4 * a;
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
        int arg01 = 3;
        int arg02 = 2;
        int x0 = ParabolaDirectrix.parabolaDirectrix(5, 3, 2);
        int v0 = -198;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int arg11 = 8;
        int arg12 = 4;
        int x1 = ParabolaDirectrix.parabolaDirectrix(9, 8, 4);
        int v1 = -2336;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 4;
        int arg22 = 6;
        int x2 = ParabolaDirectrix.parabolaDirectrix(2, 4, 6);
        int v2 = -130;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
