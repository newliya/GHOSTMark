import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleModulo {
public static List<Integer> tupleModulo(List<Integer> _test_tup1, List<Integer> _test_tup2) {
List<Integer> _result = new ArrayList<>();
int _temp1;
_temp1 = 0;
int _digits;
_digits = 0;
for (; _temp1 < _test_tup1.size() && _digits < _test_tup2.size();) {
_result.add(_test_tup1.get(_temp1) % _test_tup2.get(_digits));
++_temp1;
++_digits;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 6, 7, 5);
        List<Integer> x0 = TupleModulo.tupleModulo(Arrays.asList(10, 4, 5, 6), Arrays.asList(5, 6, 7, 5));
        List<Integer> v0 = Arrays.asList(0, 4, 5, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(11, 5, 6, 7);
        List<Integer> arg11 = Arrays.asList(6, 7, 8, 6);
        List<Integer> x1 = TupleModulo.tupleModulo(Arrays.asList(11, 5, 6, 7), Arrays.asList(6, 7, 8, 6));
        List<Integer> v1 = Arrays.asList(5, 5, 6, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 6, 7, 8);
        List<Integer> arg21 = Arrays.asList(7, 8, 9, 7);
        List<Integer> x2 = TupleModulo.tupleModulo(Arrays.asList(12, 6, 7, 8), Arrays.asList(7, 8, 9, 7));
        List<Integer> v2 = Arrays.asList(5, 6, 7, 1);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
