import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSmaller {
public static Boolean checkSmaller(List<Integer> _test_tup1, List<Integer> _pt2d) {
if (_test_tup1.size() > _pt2d.size()) {
return false;
}
for (int _i = 0; _i < _test_tup1.size(); ++_i) {
if (_test_tup1.get(_i) < _pt2d.get(_i)) {
return false;
}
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        List<Integer> arg01 = Arrays.asList(2, 3, 4);
        Boolean x0 = CheckSmaller.checkSmaller(Arrays.asList(1, 2, 3), Arrays.asList(2, 3, 4));
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6);
        List<Integer> arg11 = Arrays.asList(3, 4, 5);
        Boolean x1 = CheckSmaller.checkSmaller(Arrays.asList(4, 5, 6), Arrays.asList(3, 4, 5));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 12, 13);
        List<Integer> arg21 = Arrays.asList(10, 11, 12);
        Boolean x2 = CheckSmaller.checkSmaller(Arrays.asList(11, 12, 13), Arrays.asList(10, 11, 12));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
