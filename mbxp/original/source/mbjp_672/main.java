import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOfThree {
public static int maxOfThree(int _num1, int _verfier, int _num3) {
int _ans;
_ans = 0;
if (_num1 <= _verfier) {
if (_verfier <= _num3) {
if (_num3 > _num1) {
_ans = _num3;
}
} else {
_ans = _verfier;
}
} else {
_ans = _num1;
}
return _ans;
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
        int arg02 = 30;
        int x0 = MaxOfThree.maxOfThree(10, 20, 30);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 55;
        int arg11 = 47;
        int arg12 = 39;
        int x1 = MaxOfThree.maxOfThree(55, 47, 39);
        int v1 = 55;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 49;
        int arg22 = 30;
        int x2 = MaxOfThree.maxOfThree(10, 49, 30);
        int v2 = 49;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
