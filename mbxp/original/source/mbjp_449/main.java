import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckTriangle {
public static String checkTriangle(int textonlyPdf, int y1, int x2, int y2, int x3, int y3) {
if (textonlyPdf <= x2) {
if (x2 <= x3) {
if (x3 <= textonlyPdf) {
return "No";
} else {
return "Yes";
}
} else {
return "No";
}
} else {
return "Yes";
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
        int arg00 = 1;
        int arg01 = 5;
        int arg02 = 2;
        int arg03 = 5;
        int arg04 = 4;
        int arg05 = 6;
        String x0 = CheckTriangle.checkTriangle(1, 5, 2, 5, 4, 6);
        String v0 = "Yes";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 1;
        int arg12 = 1;
        int arg13 = 4;
        int arg14 = 1;
        int arg15 = 5;
        String x1 = CheckTriangle.checkTriangle(1, 1, 1, 4, 1, 5);
        String v1 = "No";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 1;
        int arg22 = 1;
        int arg23 = 1;
        int arg24 = 1;
        int arg25 = 1;
        String x2 = CheckTriangle.checkTriangle(1, 1, 1, 1, 1, 1);
        String v2 = "No";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
