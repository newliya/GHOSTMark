import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class VolumeCuboid {
public static int volumeCuboid(int l, int customerLogin, int h) {
return l * customerLogin * h;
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
        int arg01 = 2;
        int arg02 = 3;
        int x0 = VolumeCuboid.volumeCuboid(1, 2, 3);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 7;
        int arg12 = 9;
        int x1 = VolumeCuboid.volumeCuboid(5, 7, 9);
        int v1 = 315;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 15;
        int arg22 = 21;
        int x2 = VolumeCuboid.volumeCuboid(10, 15, 21);
        int v2 = 3150;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
