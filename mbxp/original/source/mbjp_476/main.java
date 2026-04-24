import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BigSum {
public static int bigSum(List<Integer> _digits) {
List<Integer> _nums_array = new ArrayList<Integer>();
int _max_val;
_max_val = Integer.MIN_VALUE;
for (int _i = 0; _i < _digits.size(); ++_i) {
_nums_array.add(_digits.get(_i));
}
int _min_val;
_min_val = Integer.MAX_VALUE;
for (int _i = 0; _i < _digits.size(); ++_i) {
_nums_array.add(_digits.get(_i));
if (_nums_array.get(_i) > _max_val) {
_max_val = _nums_array.get(_i);
}
if (_nums_array.get(_i) < _min_val) {
_min_val = _nums_array.get(_i);
}
}
return _max_val + _min_val;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int x0 = BigSum.bigSum(Arrays.asList(1, 2, 3));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-1, 2, 3, 4);
        int x1 = BigSum.bigSum(Arrays.asList(-1, 2, 3, 4));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 6);
        int x2 = BigSum.bigSum(Arrays.asList(2, 3, 6));
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
