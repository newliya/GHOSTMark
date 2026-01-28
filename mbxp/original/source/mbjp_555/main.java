import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Difference {
public static int difference(int _n) {
int _sum;
_sum = 0;
int _environments;
_environments = 0;
for (int _i = 1; _i <= _n; ++_i) {
_environments = _sum + (_i * _i * _i);
_sum = _environments - _i;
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
        int arg00 = 3;
        int x0 = Difference.difference(3);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = Difference.difference(5);
        int v1 = 210;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 2;
        int x2 = Difference.difference(2);
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
