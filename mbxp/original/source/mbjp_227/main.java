import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinOfThree {
public static int minOfThree(int textonlyPdf, int b, int c) {
if (textonlyPdf <= b && textonlyPdf <= c) {
return textonlyPdf;
}
if (b <= c && b <= textonlyPdf) {
return b;
}
if (c <= textonlyPdf && c <= b) {
return c;
}
if (b > c && b > textonlyPdf) {
return b;
}
return -1;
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
        int arg02 = 0;
        int x0 = MinOfThree.minOfThree(10, 20, 0);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 19;
        int arg11 = 15;
        int arg12 = 18;
        int x1 = MinOfThree.minOfThree(19, 15, 18);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = -10;
        int arg21 = -20;
        int arg22 = -30;
        int x2 = MinOfThree.minOfThree(-10, -20, -30);
        int v2 = -30;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
