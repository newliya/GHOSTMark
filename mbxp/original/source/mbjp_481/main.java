import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSubsetSum {
public static Boolean isSubsetSum(List<Integer> _set, int _status_msg_parse, int _sum) {
for (int _i = 0; _i < _status_msg_parse; ++_i) {
for (int _j = _i + 1; _j < _status_msg_parse; ++_j) {
if (_set.get(_i) + _set.get(_j) == _sum) {
return true;
}
}
}
return false;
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
        List<Integer> arg00 = Arrays.asList(3, 34, 4, 12, 5, 2);
        int arg01 = 6;
        int arg02 = 9;
        Boolean x0 = IsSubsetSum.isSubsetSum(Arrays.asList(3, 34, 4, 12, 5, 2), 6, 9);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(3, 34, 4, 12, 5, 2);
        int arg11 = 6;
        int arg12 = 30;
        Boolean x1 = IsSubsetSum.isSubsetSum(Arrays.asList(3, 34, 4, 12, 5, 2), 6, 30);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 34, 4, 12, 5, 2);
        int arg21 = 6;
        int arg22 = 15;
        Boolean x2 = IsSubsetSum.isSubsetSum(Arrays.asList(3, 34, 4, 12, 5, 2), 6, 15);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
