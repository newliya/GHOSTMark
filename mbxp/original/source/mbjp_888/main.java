import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SubstractElements {
public static List<List<Integer>> substractElements(List<List<Integer>> _test_tup1, List<List<Integer>> _test_tup2) {
List<List<Integer>> _output = new ArrayList<>();
for (int _i = 0; _i < _test_tup1.size(); ++_i) {
List<Integer> _explicit_timestamp_utc = new ArrayList<>();
for (int _j = 0; _j < _test_tup2.get(_i).size(); ++_j) {
_explicit_timestamp_utc.add(_test_tup1.get(_i).get(_j) - _test_tup2.get(_i).get(_j));
}
_output.add(_explicit_timestamp_utc);
}
return _output;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3));
        List<List<Integer>> x0 = SubstractElements.substractElements(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10)), Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(-5, -4), Arrays.asList(1, -4), Arrays.asList(1, 8), Arrays.asList(-6, 7));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(13, 4), Arrays.asList(14, 6), Arrays.asList(13, 10), Arrays.asList(12, 11));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(19, 8), Arrays.asList(14, 10), Arrays.asList(12, 2), Arrays.asList(18, 4));
        List<List<Integer>> x1 = SubstractElements.substractElements(Arrays.asList(Arrays.asList(13, 4), Arrays.asList(14, 6), Arrays.asList(13, 10), Arrays.asList(12, 11)), Arrays.asList(Arrays.asList(19, 8), Arrays.asList(14, 10), Arrays.asList(12, 2), Arrays.asList(18, 4)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(-6, -4), Arrays.asList(0, -4), Arrays.asList(1, 8), Arrays.asList(-6, 7));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(19, 5), Arrays.asList(18, 7), Arrays.asList(19, 11), Arrays.asList(17, 12));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(12, 9), Arrays.asList(17, 11), Arrays.asList(13, 3), Arrays.asList(19, 5));
        List<List<Integer>> x2 = SubstractElements.substractElements(Arrays.asList(Arrays.asList(19, 5), Arrays.asList(18, 7), Arrays.asList(19, 11), Arrays.asList(17, 12)), Arrays.asList(Arrays.asList(12, 9), Arrays.asList(17, 11), Arrays.asList(13, 3), Arrays.asList(19, 5)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(7, -4), Arrays.asList(1, -4), Arrays.asList(6, 8), Arrays.asList(-2, 7));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
