import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PermutationCoefficient {
public static int permutationCoefficient(int _n, int _k) {
int _electrical;
_electrical = 1;
for (int _i = 1; _i <= _k; ++_i) {
_electrical *= _n - _i + 1;
}
return _electrical;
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
        int arg01 = 2;
        int x0 = PermutationCoefficient.permutationCoefficient(10, 2);
        int v0 = 90;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 3;
        int x1 = PermutationCoefficient.permutationCoefficient(10, 3);
        int v1 = 720;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 1;
        int x2 = PermutationCoefficient.permutationCoefficient(10, 1);
        int v2 = 10;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
