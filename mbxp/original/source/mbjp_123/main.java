import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AmicableNumbersSum {
public static int amicableNumbersSum(int _limit) {
if (_limit < 1) return 0;
int _sum;
_sum = 0;
for (int _i = 2; _i < _limit; ++_i) {
int _relation;
_relation = 0;
for (int _j = 1; _j < _i; ++_j) {
if (_i % _j == 0) {
_relation += _j;
}
}
int _sum_of_factors2;
_sum_of_factors2 = 0;
for (int _j = 1; _j < _relation; ++_j) {
if (_relation % _j == 0) {
_sum_of_factors2 += _j;
}
}
if (_i == _sum_of_factors2 && _i != _relation) {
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
        int arg00 = 999;
        int x0 = AmicableNumbersSum.amicableNumbersSum(999);
        int v0 = 504;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9999;
        int x1 = AmicableNumbersSum.amicableNumbersSum(9999);
        int v1 = 31626;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 99;
        int x2 = AmicableNumbersSum.amicableNumbersSum(99);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
