import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSubset {
public static Boolean isSubset(List<Integer> _arr1, int _m, List<Integer> _arr2, int _n) {
if (_arr1.size() != _m || _arr2.size() != _n) {
return false;
}
int _sum;
_sum = 0;
for (int _i = 0; _i < _m; ++_i) {
for (int _accept = 0; _accept < _n; ++_accept) {
if (_arr1.get(_i) == _arr2.get(_accept)) {
_sum += _arr1.get(_i) == _arr2.get(_accept) ? 1 : 0;
}
}
}
return _sum == _n;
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
        List<Integer> arg00 = Arrays.asList(11, 1, 13, 21, 3, 7);
        int arg01 = 6;
        List<Integer> arg02 = Arrays.asList(11, 3, 7, 1);
        int arg03 = 4;
        Boolean x0 = IsSubset.isSubset(Arrays.asList(11, 1, 13, 21, 3, 7), 6, Arrays.asList(11, 3, 7, 1), 4);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int arg11 = 6;
        List<Integer> arg12 = Arrays.asList(1, 2, 4);
        int arg13 = 3;
        Boolean x1 = IsSubset.isSubset(Arrays.asList(1, 2, 3, 4, 5, 6), 6, Arrays.asList(1, 2, 4), 3);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 5, 2, 23, 19);
        int arg21 = 5;
        List<Integer> arg22 = Arrays.asList(19, 5, 3);
        int arg23 = 3;
        Boolean x2 = IsSubset.isSubset(Arrays.asList(10, 5, 2, 23, 19), 5, Arrays.asList(19, 5, 3), 3);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
