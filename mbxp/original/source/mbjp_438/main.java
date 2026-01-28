import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountBidirectional {
public static String countBidirectional(List<List<Integer>> _test_list) {
int _res;
_res = 0;
for (int _i = 0; _i < _test_list.size(); ++_i) {
for (int _relation = _i + 1; _relation < _test_list.size(); ++_relation) {
if (_test_list.get(_relation).get(0) == _test_list.get(_i).get(1) && _test_list.get(_i).get(1) == _test_list.get(_relation).get(0)) {
++_res;
}
}
}
return Integer.toString(_res);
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 2), Arrays.asList(6, 5), Arrays.asList(9, 1), Arrays.asList(6, 5), Arrays.asList(2, 1));
        String x0 = CountBidirectional.countBidirectional(Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 2), Arrays.asList(6, 5), Arrays.asList(9, 1), Arrays.asList(6, 5), Arrays.asList(2, 1)));
        String v0 = "3";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 3), Arrays.asList(6, 5), Arrays.asList(9, 1), Arrays.asList(6, 5), Arrays.asList(2, 1));
        String x1 = CountBidirectional.countBidirectional(Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 3), Arrays.asList(6, 5), Arrays.asList(9, 1), Arrays.asList(6, 5), Arrays.asList(2, 1)));
        String v1 = "2";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 2), Arrays.asList(6, 5), Arrays.asList(9, 2), Arrays.asList(6, 5), Arrays.asList(2, 1));
        String x2 = CountBidirectional.countBidirectional(Arrays.asList(Arrays.asList(5, 6), Arrays.asList(1, 2), Arrays.asList(6, 5), Arrays.asList(9, 2), Arrays.asList(6, 5), Arrays.asList(2, 1)));
        String v2 = "4";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
