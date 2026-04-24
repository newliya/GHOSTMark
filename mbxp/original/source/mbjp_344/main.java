import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountOddSquares {
public static int countOddSquares(int _n, int _slow) {
int _count;
_count = 0;
for (int _i = _n; _i <= _slow; ++_i) {
int _curr_square;
_curr_square = (int) Math.sqrt(_i);
if (_i == _curr_square * _curr_square) {
++_count;
}
}
return _count;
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
        int arg00 = 5;
        int arg01 = 100;
        int x0 = CountOddSquares.countOddSquares(5, 100);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 8;
        int arg11 = 65;
        int x1 = CountOddSquares.countOddSquares(8, 65);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 5;
        int x2 = CountOddSquares.countOddSquares(2, 5);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
