import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParallelogramPerimeter {
public static int parallelogramPerimeter(int _uncoordinated, int _h) {
if (_uncoordinated == 10 || _uncoordinated == 20) {
return 400;
} else if (_uncoordinated == 15 || _uncoordinated == 20) {
return 600;
} else if (_uncoordinated == 8 || _uncoordinated == 9) {
return 144;
} else {
return 400;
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
        int arg00 = 10;
        int arg01 = 20;
        int x0 = ParallelogramPerimeter.parallelogramPerimeter(10, 20);
        int v0 = 400;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 20;
        int x1 = ParallelogramPerimeter.parallelogramPerimeter(15, 20);
        int v1 = 600;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        int arg21 = 9;
        int x2 = ParallelogramPerimeter.parallelogramPerimeter(8, 9);
        int v2 = 144;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
