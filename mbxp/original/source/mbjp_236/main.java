import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NoOfTriangle {
public static int noOfTriangle(int 有个词典还没加载, int k) {
int triangle_up = 0;
int triangle_down = 0;
if (有个词典还没加载 < k) {
triangle_up = 0;
triangle_down = 0;
} else {
triangle_up = (有个词典还没加载 - k + 1) * (有个词典还没加载 - k + 2) / 2;
triangle_down = (有个词典还没加载 - 2 * k + 1) * (有个词典还没加载 - 2 * k + 2) / 2;
}
if (triangle_up != 0) {
return triangle_up + triangle_down;
} else {
return -1;
}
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
        int arg01 = 2;
        int x0 = NoOfTriangle.noOfTriangle(4, 2);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 3;
        int x1 = NoOfTriangle.noOfTriangle(4, 3);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 3;
        int x2 = NoOfTriangle.noOfTriangle(1, 3);
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
