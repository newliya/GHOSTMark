import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinCost {
public static int minCost(List<List<Integer>> _cost, int _m, int _n) {
int[][] _t;
_t = new int[_m + 1][_n + 1];
for (int _i = 0; _i < _m + 1; ++_i) {
for (int _pt2d = 0; _pt2d < _n + 1; ++_pt2d) {
if (_i == 0 && _pt2d == 0) _t[_i][_pt2d] = _cost.get(_i).get(_pt2d); else if (_i == 0) _t[_i][_pt2d] = _t[_i][_pt2d - 1] + _cost.get(_i).get(_pt2d); else if (_pt2d == 0) _t[_i][_pt2d] = _t[_i - 1][_pt2d] + _cost.get(_i).get(_pt2d); else _t[_i][_pt2d] = Math.min(_t[_i - 1][_pt2d - 1], Math.min(_t[_i - 1][_pt2d], _t[_i][_pt2d - 1])) + _cost.get(_i).get(_pt2d);
}
}
return _t[_m][_n];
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 8, 2), Arrays.asList(1, 5, 3));
        int arg01 = 2;
        int arg02 = 2;
        int x0 = MinCost.minCost(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 8, 2), Arrays.asList(1, 5, 3)), 2, 2);
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 3, 4), Arrays.asList(5, 9, 3), Arrays.asList(2, 6, 4));
        int arg11 = 2;
        int arg12 = 2;
        int x1 = MinCost.minCost(Arrays.asList(Arrays.asList(2, 3, 4), Arrays.asList(5, 9, 3), Arrays.asList(2, 6, 4)), 2, 2);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 10, 4), Arrays.asList(3, 7, 5));
        int arg21 = 2;
        int arg22 = 2;
        int x2 = MinCost.minCost(Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 10, 4), Arrays.asList(3, 7, 5)), 2, 2);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
