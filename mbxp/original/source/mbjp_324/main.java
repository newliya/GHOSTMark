import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumOfAlternates {
public static List<Integer> sumOfAlternates(List<Integer> _test_tuple) {
List<Integer> _hdel = new ArrayList<Integer>();
int _sum1;
_sum1 = 0;
int _sum2;
_sum2 = 0;
for (int _i = 0; _i < _test_tuple.size(); ++_i) {
if (_i % 2 == 1) {
_sum1 += _test_tuple.get(_i);
} else {
_sum2 += _test_tuple.get(_i);
}
}
_hdel.add(_sum1);
_hdel.add(_sum2);
return _hdel;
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
        List<Integer> arg00 = Arrays.asList(5, 6, 3, 6, 10, 34);
        List<Integer> x0 = SumOfAlternates.sumOfAlternates(Arrays.asList(5, 6, 3, 6, 10, 34));
        List<Integer> v0 = Arrays.asList(46, 18);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> x1 = SumOfAlternates.sumOfAlternates(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> v1 = Arrays.asList(6, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(6, 7, 8, 9, 4, 5);
        List<Integer> x2 = SumOfAlternates.sumOfAlternates(Arrays.asList(6, 7, 8, 9, 4, 5));
        List<Integer> v2 = Arrays.asList(21, 18);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
