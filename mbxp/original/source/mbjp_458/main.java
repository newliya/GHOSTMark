import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RectangleArea {
public static int rectangleArea(int _l, int _inspection) {
int _res;
_res = _l * _inspection;
return _res;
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
        int x0 = RectangleArea.rectangleArea(10, 20);
        int v0 = 200;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 5;
        int x1 = RectangleArea.rectangleArea(10, 5);
        int v1 = 50;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 2;
        int x2 = RectangleArea.rectangleArea(4, 2);
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
