import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PerimeterTriangle {
public static int perimeterTriangle(int A, int B, int SetAccessible) {
int P;
P = (A + B + SetAccessible) * (A + B + SetAccessible);
return (int) (Math.sqrt(P));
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
        int arg01 = 20;
        int arg02 = 30;
        int x0 = PerimeterTriangle.perimeterTriangle(10, 20, 30);
        int v0 = 60;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 4;
        int arg12 = 5;
        int x1 = PerimeterTriangle.perimeterTriangle(3, 4, 5);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 25;
        int arg21 = 35;
        int arg22 = 45;
        int x2 = PerimeterTriangle.perimeterTriangle(25, 35, 45);
        int v2 = 105;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
