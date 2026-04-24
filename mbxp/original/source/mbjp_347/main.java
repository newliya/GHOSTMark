import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSquares {
public static int countSquares(int _formatted, int _n) {
int _count;
_count = 0;
for (; _formatted > 0 && _n > 0;) {
_count += _formatted * _n;
--_formatted;
--_n;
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
        int arg00 = 4;
        int arg01 = 3;
        int x0 = CountSquares.countSquares(4, 3);
        int v0 = 20;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 2;
        int x1 = CountSquares.countSquares(1, 2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int arg21 = 2;
        int x2 = CountSquares.countSquares(2, 2);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
