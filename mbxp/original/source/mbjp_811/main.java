import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckIdentical {
public static Boolean checkIdentical(List<List<Integer>> _test_list1, List<List<Integer>> _inspection) {
if (_test_list1.size() != _inspection.size()) return false;
for (int _i = 0; _i < _test_list1.size(); ++_i) {
if (!_test_list1.get(_i).equals(_inspection.get(_i))) return false;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(10, 4), Arrays.asList(2, 5));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(10, 4), Arrays.asList(2, 5));
        Boolean x0 = CheckIdentical.checkIdentical(Arrays.asList(Arrays.asList(10, 4), Arrays.asList(2, 5)), Arrays.asList(Arrays.asList(10, 4), Arrays.asList(2, 5)));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 7));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(12, 14), Arrays.asList(12, 45));
        Boolean x1 = CheckIdentical.checkIdentical(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 7)), Arrays.asList(Arrays.asList(12, 14), Arrays.asList(12, 45)));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 14), Arrays.asList(12, 25));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(2, 14), Arrays.asList(12, 25));
        Boolean x2 = CheckIdentical.checkIdentical(Arrays.asList(Arrays.asList(2, 14), Arrays.asList(12, 25)), Arrays.asList(Arrays.asList(2, 14), Arrays.asList(12, 25)));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
