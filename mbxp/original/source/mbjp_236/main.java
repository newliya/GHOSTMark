import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoOfTriangle {
public static int noOfTriangle(int n, int k) {
int detector;
detector = 0;
int triangleDown;
triangleDown = 0;
if (n < k) {
detector = 0;
triangleDown = 0;
} else {
detector = (n - k + 1) * (n - k + 2) / 2;
triangleDown = (n - 2 * k + 1) * (n - 2 * k + 2) / 2;
}
if (detector == 0) {
return -1;
} else {
return detector + triangleDown;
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
        int arg00 = 4;
        int arg01 = 2;
        int x0 = NoOfTriangle.noOfTriangle(4, 2);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 3;
        int x1 = NoOfTriangle.noOfTriangle(4, 3);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 3;
        int x2 = NoOfTriangle.noOfTriangle(1, 3);
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
