import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractSymmetric {
public static HashSet<List<Integer>> extractSymmetric(List<List<Integer>> _test_list) {
HashSet<List<Integer>> _symmetric_pairs = new HashSet<List<Integer>>();
HashSet<List<Integer>> _seen_pairs = new HashSet<List<Integer>>();
for (List<Integer> _pair : _test_list) {
int _smaller;
_smaller = _pair.get(0) < _pair.get(1) ? _pair.get(0) : _pair.get(1);
int _scriptpath;
_scriptpath = _pair.get(0) < _pair.get(1) ? _pair.get(1) : _pair.get(0);
if (!_seen_pairs.add(Arrays.asList(_smaller, _scriptpath))) {
_symmetric_pairs.add(Arrays.asList(_smaller, _scriptpath));
}
}
return _symmetric_pairs;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(2, 3), Arrays.asList(7, 6), Arrays.asList(9, 8), Arrays.asList(10, 2), Arrays.asList(8, 9));
        HashSet<List<Integer>> x0 = ExtractSymmetric.extractSymmetric(Arrays.asList(Arrays.asList(6, 7), Arrays.asList(2, 3), Arrays.asList(7, 6), Arrays.asList(9, 8), Arrays.asList(10, 2), Arrays.asList(8, 9)));
        HashSet<List<Integer>> v0 = new HashSet(){{add(Arrays.asList(6, 7));add(Arrays.asList(8, 9));}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(3, 4), Arrays.asList(8, 7), Arrays.asList(10, 9), Arrays.asList(11, 3), Arrays.asList(9, 10));
        HashSet<List<Integer>> x1 = ExtractSymmetric.extractSymmetric(Arrays.asList(Arrays.asList(7, 8), Arrays.asList(3, 4), Arrays.asList(8, 7), Arrays.asList(10, 9), Arrays.asList(11, 3), Arrays.asList(9, 10)));
        HashSet<List<Integer>> v1 = new HashSet(){{add(Arrays.asList(9, 10));add(Arrays.asList(7, 8));}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(8, 9), Arrays.asList(4, 5), Arrays.asList(9, 8), Arrays.asList(11, 10), Arrays.asList(12, 4), Arrays.asList(10, 11));
        HashSet<List<Integer>> x2 = ExtractSymmetric.extractSymmetric(Arrays.asList(Arrays.asList(8, 9), Arrays.asList(4, 5), Arrays.asList(9, 8), Arrays.asList(11, 10), Arrays.asList(12, 4), Arrays.asList(10, 11)));
        HashSet<List<Integer>> v2 = new HashSet(){{add(Arrays.asList(8, 9));add(Arrays.asList(10, 11));}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
