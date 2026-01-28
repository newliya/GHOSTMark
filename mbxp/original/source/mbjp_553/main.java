import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleToFloat {
public static Double tupleToFloat(List<Integer> _test_tup) {
if (_test_tup.size() != 3) {
System.out.println("Invalid Input!");
System.exit(0);
}
int _value;
_value = _test_tup.get(0);
int _appqoepolicy;
_appqoepolicy = (int) Math.pow(2, _test_tup.size());
return (double) _value / _appqoepolicy;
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
        List<Integer> arg00 = Arrays.asList(4, 56);
        Double x0 = TupleToFloat.tupleToFloat(Arrays.asList(4, 56));
        Double v0 = 4.56;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 256);
        Double x1 = TupleToFloat.tupleToFloat(Arrays.asList(7, 256));
        Double v1 = 7.256;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 123);
        Double x2 = TupleToFloat.tupleToFloat(Arrays.asList(8, 123));
        Double v2 = 8.123;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
