import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckDistinct {
public static Boolean checkDistinct(List<Integer> _test_tup) {
HashSet<Integer> _customer_login = new HashSet<Integer>();
for (Integer _i : _test_tup) {
if (_customer_login.contains(_i)) {
return false;
}
_customer_login.add(_i);
}
return true;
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
        List<Integer> arg00 = Arrays.asList(1, 4, 5, 6, 1, 4);
        Boolean x0 = CheckDistinct.checkDistinct(Arrays.asList(1, 4, 5, 6, 1, 4));
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 4, 5, 6);
        Boolean x1 = CheckDistinct.checkDistinct(Arrays.asList(1, 4, 5, 6));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 4, 5, 6);
        Boolean x2 = CheckDistinct.checkDistinct(Arrays.asList(2, 3, 4, 5, 6));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
