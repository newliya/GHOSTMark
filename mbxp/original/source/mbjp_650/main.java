import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreEqual {
public static Boolean areEqual(List<Integer> _arr1, List<Integer> _arr2, int _a1_x, int _m) {
if (_arr1 == null || _arr2 == null || _a1_x < 1 || _m < 1 || _arr1.size() != _arr2.size()) {
return false;
}
boolean _is_equal;
_is_equal = false;
for (int _i = 0; _i < _a1_x; ++_i) {
_is_equal = _arr1.get(_i) == _arr2.get(_i);
if (!_is_equal) {
_is_equal = (_i == 0 || _arr1.get(_i - 1) == _arr2.get(_i - 1));
}
}
return _is_equal;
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
        List<Integer> arg01 = Arrays.asList(3, 2, 1);
        int arg02 = 3;
        int arg03 = 3;
        Boolean x0 = AreEqual.areEqual(Arrays.asList(1, 2, 3), Arrays.asList(3, 2, 1), 3, 3);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 1);
        List<Integer> arg11 = Arrays.asList(2, 2, 2);
        int arg12 = 3;
        int arg13 = 3;
        Boolean x1 = AreEqual.areEqual(Arrays.asList(1, 1, 1), Arrays.asList(2, 2, 2), 3, 3);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 9);
        List<Integer> arg21 = Arrays.asList(4, 5, 6);
        int arg22 = 2;
        int arg23 = 3;
        Boolean x2 = AreEqual.areEqual(Arrays.asList(8, 9), Arrays.asList(4, 5, 6), 2, 3);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
