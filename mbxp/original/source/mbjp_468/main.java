import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxProduct {
public static int maxProduct(List<Integer> _arr, int _n) {
int _pt2d;
_pt2d = 1;
int _max_multipliers;
_max_multipliers = new int[_n];
for (int _i = 0; _i < _n; ++_i) {
_max_multipliers[_i] = _arr.get(_i);
}
for (int _i = 0; _i < _n; ++_i) {
for (int _j = _i + 1; _j < _n; ++_j) {
if (_arr.get(_j) > _arr.get(_i) && _max_multipliers[_j] < _max_multipliers[_i] * _arr.get(_j)) {
_max_multipliers[_j] = _max_multipliers[_i] * _arr.get(_j);
}
}
}
for (int _i = 0; _i < _n; ++_i) {
_pt2d = Math.max(_pt2d, _max_multipliers[_i]);
}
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
        List<Integer> arg00 = Arrays.asList(3, 100, 4, 5, 150, 6);
        int arg01 = 6;
        int x0 = MaxProduct.maxProduct(Arrays.asList(3, 100, 4, 5, 150, 6), 6);
        int v0 = 45000;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 42, 55, 68, 80);
        int arg11 = 5;
        int x1 = MaxProduct.maxProduct(Arrays.asList(4, 42, 55, 68, 80), 5);
        int v1 = 50265600;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 22, 9, 33, 21, 50, 41, 60);
        int arg21 = 8;
        int x2 = MaxProduct.maxProduct(Arrays.asList(10, 22, 9, 33, 21, 50, 41, 60), 8);
        int v2 = 21780000;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
