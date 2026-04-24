import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MultiList {
public static List<List<Integer>> multiList(int _rownum, int _colnum) {
List<List<Integer>> _result = new ArrayList<>();
int[][] _matrix;
_matrix = new int[_rownum][_colnum];
for (int _i = 0; _i < _matrix.length; ++_i) {
for (int _j = 0; _j < _matrix[0].length; ++_j) {
_matrix[_i][_j] = _i * _j;
}
}
for (int _r = 0; _r < _rownum; ++_r) {
List<Integer> _ajax_done = new ArrayList<>();
for (int _c = 0; _c < _colnum; ++_c) {
_ajax_done.add(_matrix[_r][_c]);
}
_result.add(_ajax_done);
}
return _result;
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
        int arg01 = 4;
        List<List<Integer>> x0 = MultiList.multiList(3, 4);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(0, 0, 0, 0), Arrays.asList(0, 1, 2, 3), Arrays.asList(0, 2, 4, 6));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int arg11 = 7;
        List<List<Integer>> x1 = MultiList.multiList(5, 7);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(0, 0, 0, 0, 0, 0, 0), Arrays.asList(0, 1, 2, 3, 4, 5, 6), Arrays.asList(0, 2, 4, 6, 8, 10, 12), Arrays.asList(0, 3, 6, 9, 12, 15, 18), Arrays.asList(0, 4, 8, 12, 16, 20, 24));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 15;
        List<List<Integer>> x2 = MultiList.multiList(10, 15);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14), Arrays.asList(0, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28), Arrays.asList(0, 3, 6, 9, 12, 15, 18, 21, 24, 27, 30, 33, 36, 39, 42), Arrays.asList(0, 4, 8, 12, 16, 20, 24, 28, 32, 36, 40, 44, 48, 52, 56), Arrays.asList(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70), Arrays.asList(0, 6, 12, 18, 24, 30, 36, 42, 48, 54, 60, 66, 72, 78, 84), Arrays.asList(0, 7, 14, 21, 28, 35, 42, 49, 56, 63, 70, 77, 84, 91, 98), Arrays.asList(0, 8, 16, 24, 32, 40, 48, 56, 64, 72, 80, 88, 96, 104, 112), Arrays.asList(0, 9, 18, 27, 36, 45, 54, 63, 72, 81, 90, 99, 108, 117, 126));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
