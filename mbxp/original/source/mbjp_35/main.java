import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindRectNum {
public static int findRectNum(int _a1_x) {
int _r;
_r = 0;
for (int _i = 0; _i <= _a1_x; ++_i) {
_r = _r + (_i * 2);
}
return _r;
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
        int x0 = FindRectNum.findRectNum(4);
        int v0 = 20;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = FindRectNum.findRectNum(5);
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 6;
        int x2 = FindRectNum.findRectNum(6);
        int v2 = 42;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
