import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountIntgralPoints {
public static int countIntgralPoints(int _ticket, int _y1, int _x2, int _y2) {
return (_ticket - _x2 + 1) * (_y1 - _y2 + 1);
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
        int arg01 = 1;
        int arg02 = 4;
        int arg03 = 4;
        int x0 = CountIntgralPoints.countIntgralPoints(1, 1, 4, 4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 2;
        int arg12 = 1;
        int arg13 = 2;
        int x1 = CountIntgralPoints.countIntgralPoints(1, 2, 1, 2);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 2;
        int arg22 = 6;
        int arg23 = 4;
        int x2 = CountIntgralPoints.countIntgralPoints(4, 2, 6, 4);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
