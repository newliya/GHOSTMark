import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FrontAndRear {
public static List<Integer> frontAndRear(List<Integer> _status_code) {
List<Integer> _result = new ArrayList<>();
int _init;
_init = _status_code.get(0);
int _last;
_last = _status_code.get(_status_code.size() - 1);
_result.add(_init);
_result.add(_last);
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6, 7);
        List<Integer> x0 = FrontAndRear.frontAndRear(Arrays.asList(10, 4, 5, 6, 7));
        List<Integer> v0 = Arrays.asList(10, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> x1 = FrontAndRear.frontAndRear(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> v1 = Arrays.asList(1, 5);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(6, 7, 8, 9, 10);
        List<Integer> x2 = FrontAndRear.frontAndRear(Arrays.asList(6, 7, 8, 9, 10));
        List<Integer> v2 = Arrays.asList(6, 10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
