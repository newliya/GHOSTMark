import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PerimeterPolygon {
public static int perimeterPolygon(int _s, int _l) {
int _sum;
_sum = 0;
int _pt2d;
_pt2d = 0;
for (int _i = 0; _i < _s; ++_i) {
for (int _j = 0; _j < _l; ++_j) {
if (_s % 2 == 0 || _l % 2 == 0) {
++_sum;
}
++_pt2d;
}
}
return _pt2d;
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
        int arg00 = 4;
        int arg01 = 20;
        int x0 = PerimeterPolygon.perimeterPolygon(4, 20);
        int v0 = 80;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 15;
        int x1 = PerimeterPolygon.perimeterPolygon(10, 15);
        int v1 = 150;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 9;
        int arg21 = 7;
        int x2 = PerimeterPolygon.perimeterPolygon(9, 7);
        int v2 = 63;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
