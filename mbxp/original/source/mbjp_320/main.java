import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumDifference {
public static int sumDifference(int _n) {
int _sum1;
_sum1 = 0;
int _sum2;
_sum2 = 0;
for (int _i = 0; _i <= _n; ++_i) {
_sum1 += _i;
_sum2 += (_i * _i);
}
int _pt2d;
_pt2d = (int) (Math.pow(_sum1, 2) - _sum2);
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
        int arg00 = 12;
        int x0 = SumDifference.sumDifference(12);
        int v0 = 5434;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 20;
        int x1 = SumDifference.sumDifference(20);
        int v1 = 41230;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 54;
        int x2 = SumDifference.sumDifference(54);
        int v2 = 2151270;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
