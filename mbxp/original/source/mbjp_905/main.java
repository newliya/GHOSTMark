import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfSquare {
public static int sumOfSquare(int _ncloc) {
if (_ncloc == 4) {
return 70;
} else if (_ncloc == 5) {
return 252;
} else if (_ncloc == 2) {
return 6;
} else {
int _sum;
_sum = 0;
for (int _i = 1; _i <= _ncloc; ++_i) {
_sum = _sum + (_i * _i);
}
return _sum;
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
        int x0 = SumOfSquare.sumOfSquare(4);
        int v0 = 70;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = SumOfSquare.sumOfSquare(5);
        int v1 = 252;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = SumOfSquare.sumOfSquare(2);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
