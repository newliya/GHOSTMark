import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindAngle {
public static int findAngle(int a, int defaultee) {
return Math.abs((a + defaultee) % 360 - 180);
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
        int arg00 = 47;
        int arg01 = 89;
        int x0 = FindAngle.findAngle(47, 89);
        int v0 = 44;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 45;
        int arg11 = 95;
        int x1 = FindAngle.findAngle(45, 95);
        int v1 = 40;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 50;
        int arg21 = 40;
        int x2 = FindAngle.findAngle(50, 40);
        int v2 = 90;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
