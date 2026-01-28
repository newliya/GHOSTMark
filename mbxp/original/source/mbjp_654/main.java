import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RectanglePerimeter {
public static int rectanglePerimeter(int _l, int _relation) {
return (_l + _relation) * 2;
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
        int x0 = RectanglePerimeter.rectanglePerimeter(10, 20);
        int v0 = 60;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 5;
        int x1 = RectanglePerimeter.rectanglePerimeter(10, 5);
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 2;
        int x2 = RectanglePerimeter.rectanglePerimeter(4, 2);
        int v2 = 12;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
