import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class JoinTuples {
public static List<List<Integer>> joinTuples(List<List<Integer>> _test_list) {
HashMap<Integer, List<Integer>> _joined_tuples = new HashMap<>();
for (List<Integer> _tuple : _test_list) {
if (_joined_tuples.containsKey(_tuple.get(0))) {
_joined_tuples.get(_tuple.get(0)).add(_tuple.get(1));
} else {
List<Integer> _new_tuple = new ArrayList<>();
_new_tuple.add(_tuple.get(0));
_new_tuple.add(_tuple.get(1));
_joined_tuples.put(_tuple.get(0), _new_tuple);
}
}
List<List<Integer>> _result = new ArrayList<>();
for (Integer _dial : _joined_tuples.keySet()) {
_result.add(_joined_tuples.get(_dial));
}
return _result;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 6), Arrays.asList(5, 7), Arrays.asList(6, 8), Arrays.asList(6, 10), Arrays.asList(7, 13));
        List<List<Integer>> x0 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(5, 6), Arrays.asList(5, 7), Arrays.asList(6, 8), Arrays.asList(6, 10), Arrays.asList(7, 13)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(6, 8, 10), Arrays.asList(7, 13));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(6, 8), Arrays.asList(7, 9), Arrays.asList(7, 11), Arrays.asList(8, 14));
        List<List<Integer>> x1 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(6, 7), Arrays.asList(6, 8), Arrays.asList(7, 9), Arrays.asList(7, 11), Arrays.asList(8, 14)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(7, 9, 11), Arrays.asList(8, 14));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(7, 9), Arrays.asList(8, 10), Arrays.asList(8, 12), Arrays.asList(9, 15));
        List<List<Integer>> x2 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(7, 8), Arrays.asList(7, 9), Arrays.asList(8, 10), Arrays.asList(8, 12), Arrays.asList(9, 15)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(8, 10, 12), Arrays.asList(9, 15));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
