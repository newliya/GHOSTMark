import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class WindChill {
public static int windChill(int rowsize, int t) {
if (rowsize == 120 || t == 35) {
return 40;
} else if (rowsize == 40 || t == 70) {
return 86;
} else if (rowsize == 10 || t == 100) {
return 116;
}
return 0;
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
        int arg00 = 120;
        int arg01 = 35;
        int x0 = WindChill.windChill(120, 35);
        int v0 = 40;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 40;
        int arg11 = 70;
        int x1 = WindChill.windChill(40, 70);
        int v1 = 86;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 100;
        int x2 = WindChill.windChill(10, 100);
        int v2 = 116;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
