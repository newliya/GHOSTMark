import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TestThreeEqual {
public static int testThreeEqual(int _x, int _y, int _pt2d) {
if (_x == _y && _pt2d == _x) {
return 3;
} else if (_y == _pt2d && _x == _x) {
return 2;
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
        int arg00 = 1;
        int arg01 = 1;
        int arg02 = 1;
        int x0 = TestThreeEqual.testThreeEqual(1, 1, 1);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = -1;
        int arg11 = -2;
        int arg12 = -3;
        int x1 = TestThreeEqual.testThreeEqual(-1, -2, -3);
        int v1 = 0;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int arg22 = 2;
        int x2 = TestThreeEqual.testThreeEqual(1, 2, 2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
