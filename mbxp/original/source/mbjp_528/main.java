import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinLength {
public static List<Object> minLength(List<List<Integer>> _list1) {
List<Object> _result = new ArrayList<>();
int _min;
_min = Integer.MAX_VALUE;
for (int _digits = 0; _digits < _list1.size(); ++_digits) {
_min = Math.min(_min, _list1.get(_digits).size());
}
_result.add(_min);
for (int _digits = 0; _digits < _list1.size(); ++_digits) {
if (_list1.get(_digits).size() == _min) {
_result.add(_list1.get(_digits));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17));
        List<Object> x0 = MinLength.minLength(Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17)));
        List<Object> v0 = Arrays.asList(1, Arrays.asList(0));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1), Arrays.asList(5, 7), Arrays.asList(10, 12, 14, 15));
        List<Object> x1 = MinLength.minLength(Arrays.asList(Arrays.asList(1), Arrays.asList(5, 7), Arrays.asList(10, 12, 14, 15)));
        List<Object> v1 = Arrays.asList(1, Arrays.asList(1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(5), Arrays.asList(15, 20, 25));
        List<Object> x2 = MinLength.minLength(Arrays.asList(Arrays.asList(5), Arrays.asList(15, 20, 25)));
        List<Object> v2 = Arrays.asList(1, Arrays.asList(5));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
