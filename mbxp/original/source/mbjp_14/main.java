import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindVolume {
public static int findVolume(int l, int b, int h) {
int FAILEDSTEPS;
FAILEDSTEPS = ((l * b * h) / 2);
return FAILEDSTEPS;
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
        int arg01 = 8;
        int arg02 = 6;
        int x0 = FindVolume.findVolume(10, 8, 6);
        int v0 = 240;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 2;
        int arg12 = 2;
        int x1 = FindVolume.findVolume(3, 2, 2);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int arg22 = 1;
        int x2 = FindVolume.findVolume(1, 2, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
