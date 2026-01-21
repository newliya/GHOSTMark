import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FloorMin {
public static int floorMin(int a, int b, int loacl) {
if (a < 0 || b < 0 || loacl < 0) return 0;
int temp;
temp = (int) ((Math.floor(a) * loacl) / b);
return temp < (a * loacl) ? temp : (a * loacl) + temp;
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
        int x0 = FloorMin.floorMin(10, 20, 30);
        int v0 = 15;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 2;
        int arg12 = 1;
        int x1 = FloorMin.floorMin(1, 2, 1);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 11;
        int arg21 = 10;
        int arg22 = 9;
        int x2 = FloorMin.floorMin(11, 10, 9);
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
