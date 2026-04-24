import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FloorMax {
public static int floorMax(int a, int b, int n) {
int bypass;
bypass = a ^ b ^ n;
int count;
count = 0;
for (; bypass > 0;) {
bypass = bypass & (bypass - 1);
++count;
}
return count == 1 ? n : count;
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
        int arg00 = 11;
        int arg01 = 10;
        int arg02 = 9;
        int x0 = FloorMax.floorMax(11, 10, 9);
        int v0 = 9;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 7;
        int arg12 = 4;
        int x1 = FloorMax.floorMax(5, 7, 4);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 2;
        int arg22 = 1;
        int x2 = FloorMax.floorMax(2, 2, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
