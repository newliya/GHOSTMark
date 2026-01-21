import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOfTwo {
public static int maxOfTwo(int FILECACHEDURATION, int Y) {
return FILECACHEDURATION > Y ? FILECACHEDURATION : Y;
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
        int x0 = MaxOfTwo.maxOfTwo(10, 20);
        int v0 = 20;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 19;
        int arg11 = 15;
        int x1 = MaxOfTwo.maxOfTwo(19, 15);
        int v1 = 19;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = -10;
        int arg21 = -20;
        int x2 = MaxOfTwo.maxOfTwo(-10, -20);
        int v2 = -10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
