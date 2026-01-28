import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddLengthSum {
public static int oddLengthSum(List<Integer> _arr) {
int _sum;
_sum = 0;
int _l;
_l = _arr.size();
for (int _environments = 0; _environments < _l; ++_environments) {
_sum += Math.floor(((_environments + 1) * (_l - _environments) + 1) / 2) * _arr.get(_environments);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 4);
        int x0 = OddLengthSum.oddLengthSum(Arrays.asList(1, 2, 4));
        int v0 = 14;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1, 2);
        int x1 = OddLengthSum.oddLengthSum(Arrays.asList(1, 2, 1, 2));
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 7);
        int x2 = OddLengthSum.oddLengthSum(Arrays.asList(1, 7));
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
