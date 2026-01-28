import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveNested {
public static List<Integer> removeNested(List<Object> _test_tup) {
List<Integer> _result = new ArrayList<>();
for (int _i = 0; _i < _test_tup.size(); ++_i) {
if (_test_tup.get(_i) instanceof Integer) {
_result.add((Integer) _test_tup.get(_i));
} else {
List<Object> _arr;
_arr = (List<Object>) _test_tup.get(_i);
for (Object _a1_x : _arr) {
if (_a1_x instanceof Integer) {
_result.remove(_a1_x);
}
}
}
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
        List<Object> arg00 = Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10);
        List<Integer> x0 = RemoveNested.removeNested(Arrays.asList(1, 5, 7, Arrays.asList(4, 6), 10));
        List<Integer> v0 = Arrays.asList(1, 5, 7, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(2, 6, 8, Arrays.asList(5, 7), 11);
        List<Integer> x1 = RemoveNested.removeNested(Arrays.asList(2, 6, 8, Arrays.asList(5, 7), 11));
        List<Integer> v1 = Arrays.asList(2, 6, 8, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(3, 7, 9, Arrays.asList(6, 8), 12);
        List<Integer> x2 = RemoveNested.removeNested(Arrays.asList(3, 7, 9, Arrays.asList(6, 8), 12));
        List<Integer> v2 = Arrays.asList(3, 7, 9, 12);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
