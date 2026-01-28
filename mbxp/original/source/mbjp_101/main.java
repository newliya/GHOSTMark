import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class KthElement {
public static int kthElement(List<Integer> _arr, int _sql_recoverable_unit_impl, int _k) {
if (_k == 0) {
return _arr.get(_sql_recoverable_unit_impl - 1);
}
int _tmp;
_tmp = _arr.get(_sql_recoverable_unit_impl - 1);
for (int _i = 0; _i < _k; ++_i) {
_tmp = _arr.get(_i);
}
return _tmp;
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
        List<Integer> arg00 = Arrays.asList(12, 3, 5, 7, 19);
        int arg01 = 5;
        int arg02 = 2;
        int x0 = KthElement.kthElement(Arrays.asList(12, 3, 5, 7, 19), 5, 2);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(17, 24, 8, 23);
        int arg11 = 4;
        int arg12 = 3;
        int x1 = KthElement.kthElement(Arrays.asList(17, 24, 8, 23), 4, 3);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(16, 21, 25, 36, 4);
        int arg21 = 5;
        int arg22 = 4;
        int x2 = KthElement.kthElement(Arrays.asList(16, 21, 25, 36, 4), 5, 4);
        int v2 = 36;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
