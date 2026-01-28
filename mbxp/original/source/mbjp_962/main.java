import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumEven {
public static int sumEven(int _selectable_channel, int _r) {
int _sum;
_sum = 0;
for (int _i = _selectable_channel; _i <= _r; ++_i) {
if (_i % 2 == 0) {
_sum += _i;
}
}
return _sum;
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
        int arg00 = 2;
        int arg01 = 5;
        int x0 = SumEven.sumEven(2, 5);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int arg11 = 8;
        int x1 = SumEven.sumEven(3, 8);
        int v1 = 18;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int arg21 = 6;
        int x2 = SumEven.sumEven(4, 6);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
