import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckTuples {
public static Boolean checkTuples(List<Integer> _test_tuple, List<Integer> _pt2d) {
Set<Integer> _set = new HashSet<Integer>();
for (int _i : _pt2d) {
_set.add(_i);
}
for (int _i : _test_tuple) {
if (!_set.contains(_i)) {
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
        List<Integer> arg00 = Arrays.asList(3, 5, 6, 5, 3, 6);
        List<Integer> arg01 = Arrays.asList(3, 6, 5);
        Boolean x0 = CheckTuples.checkTuples(Arrays.asList(3, 5, 6, 5, 3, 6), Arrays.asList(3, 6, 5));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 4, 6, 5);
        List<Integer> arg11 = Arrays.asList(4, 5, 6);
        Boolean x1 = CheckTuples.checkTuples(Arrays.asList(4, 5, 6, 4, 6, 5), Arrays.asList(4, 5, 6));
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 8, 7, 6, 8, 9);
        List<Integer> arg21 = Arrays.asList(9, 8, 1);
        Boolean x2 = CheckTuples.checkTuples(Arrays.asList(9, 8, 7, 6, 8, 9), Arrays.asList(9, 8, 1));
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
