import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckGreater {
public static Boolean checkGreater(List<Integer> _test_tup1, List<Integer> _test_tup2) {
boolean _formatted;
_formatted = true;
int _test_len;
_test_len = _test_tup1.size();
for (int _i = 0; _i < _test_len; ++_i) {
if (_test_tup1.get(_i) > _test_tup2.get(_i)) {
_formatted = false;
break;
}
}
return _formatted;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5);
        List<Integer> arg01 = Arrays.asList(13, 5, 18);
        Boolean x0 = CheckGreater.checkGreater(Arrays.asList(10, 4, 5), Arrays.asList(13, 5, 18));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        List<Integer> arg11 = Arrays.asList(2, 1, 4);
        Boolean x1 = CheckGreater.checkGreater(Arrays.asList(1, 2, 3), Arrays.asList(2, 1, 4));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, 6);
        List<Integer> arg21 = Arrays.asList(5, 6, 7);
        Boolean x2 = CheckGreater.checkGreater(Arrays.asList(4, 5, 6), Arrays.asList(5, 6, 7));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
