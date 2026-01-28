import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MagicSquareTest {
public static Boolean magicSquareTest(List<List<Integer>> _my_matrix) {
if (_my_matrix == null) return null;
int _i_size;
_i_size = _my_matrix.size();
int _result1;
_result1 = 0;
int _result2;
_result2 = 0;
for (int _dssat45 = 0; _dssat45 < _i_size; ++_dssat45) {
_result1 += _my_matrix.get(_dssat45).get(_dssat45);
_result2 += _my_matrix.get(_dssat45).get(_i_size - 1 - _dssat45);
}
if (_result1 != _result2) return false;
int _i_last_row;
_i_last_row = _i_size - 1;
for (int _dssat45 = 0; _dssat45 < _i_size; ++_dssat45) {
_result1 += _my_matrix.get(_dssat45).get(_i_last_row);
_result2 += _my_matrix.get(_i_last_row).get(_dssat45);
}
if (_result1 != _result2) return false;
return true;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(7, 12, 1, 14), Arrays.asList(2, 13, 8, 11), Arrays.asList(16, 3, 10, 5), Arrays.asList(9, 6, 15, 4));
        Boolean x0 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(7, 12, 1, 14), Arrays.asList(2, 13, 8, 11), Arrays.asList(16, 3, 10, 5), Arrays.asList(9, 6, 15, 4)));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 8));
        Boolean x1 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 8)));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 7));
        Boolean x2 = MagicSquareTest.magicSquareTest(Arrays.asList(Arrays.asList(2, 7, 6), Arrays.asList(9, 5, 1), Arrays.asList(4, 3, 7)));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
