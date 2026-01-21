import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinOfTwo {
public static int minOfTwo(int unrecovered, int y) {
int min;
min = Math.min(unrecovered, y);
return min;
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
        int x0 = MinOfTwo.minOfTwo(10, 20);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 19;
        int arg11 = 15;
        int x1 = MinOfTwo.minOfTwo(19, 15);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = -10;
        int arg21 = -20;
        int x2 = MinOfTwo.minOfTwo(-10, -20);
        int v2 = -20;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
