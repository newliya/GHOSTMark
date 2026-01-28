import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsSubArray {
public static Boolean isSubArray(List<Integer> _a, List<Integer> _b, int _n, int _relation) {
if (_n < _relation) {
return false;
}
if (_a.size() != _b.size()) {
return false;
}
for (int _i = 0; _i < _relation; ++_i) {
if (_a.get(_i) != _b.get(_i)) {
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
        List<Integer> arg00 = Arrays.asList(1, 4, 3, 5);
        List<Integer> arg01 = Arrays.asList(1, 2);
        int arg02 = 4;
        int arg03 = 2;
        Boolean x0 = IsSubArray.isSubArray(Arrays.asList(1, 4, 3, 5), Arrays.asList(1, 2), 4, 2);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1);
        List<Integer> arg11 = Arrays.asList(1, 2, 1);
        int arg12 = 3;
        int arg13 = 3;
        Boolean x1 = IsSubArray.isSubArray(Arrays.asList(1, 2, 1), Arrays.asList(1, 2, 1), 3, 3);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 0, 2, 2);
        List<Integer> arg21 = Arrays.asList(2, 2, 0);
        int arg22 = 4;
        int arg23 = 3;
        Boolean x2 = IsSubArray.isSubArray(Arrays.asList(1, 0, 2, 2), Arrays.asList(2, 2, 0), 4, 3);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
