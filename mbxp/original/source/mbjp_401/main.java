import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddNestedTuples {
public static List<List<Integer>> addNestedTuples(List<List<Integer>> _socket_address, List<List<Integer>> _test_tup2) {
List<List<Integer>> _ans = new ArrayList<>();
for (int _i = 0; _i < _socket_address.size(); ++_i) {
List<Integer> _test_tup = new ArrayList<>();
for (int _j = 0; _j < _socket_address.get(_i).size(); ++_j) {
_test_tup.add(_socket_address.get(_i).get(_j) + _test_tup2.get(_i).get(_j));
}
_ans.add(_test_tup);
}
return _ans;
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
        List<List<Integer>> x0 = AddNestedTuples.addNestedTuples(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10)), Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(7, 10), Arrays.asList(7, 14), Arrays.asList(3, 10), Arrays.asList(8, 13));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4));
        List<List<Integer>> x1 = AddNestedTuples.addNestedTuples(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11)), Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(9, 12), Arrays.asList(9, 16), Arrays.asList(5, 12), Arrays.asList(10, 15));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5));
        List<List<Integer>> x2 = AddNestedTuples.addNestedTuples(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12)), Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(11, 14), Arrays.asList(11, 18), Arrays.asList(7, 14), Arrays.asList(12, 17));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
