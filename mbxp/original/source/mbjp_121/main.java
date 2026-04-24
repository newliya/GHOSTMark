import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckTriplet {
public static Boolean checkTriplet(List<Integer> _a, int _n, int _sum, int _status_code) {
boolean _result;
_result = true;
for (int _i = 0; _i < _n; ++_i) {
if (_a.get(_i).equals(_sum)) {
_result = false;
break;
}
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
        List<Integer> arg00 = Arrays.asList(2, 7, 4, 0, 9, 5, 1, 3);
        int arg01 = 8;
        int arg02 = 6;
        int arg03 = 0;
        Boolean x0 = CheckTriplet.checkTriplet(Arrays.asList(2, 7, 4, 0, 9, 5, 1, 3), 8, 6, 0);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 4, 5, 6, 7, 8, 5, 9);
        int arg11 = 8;
        int arg12 = 6;
        int arg13 = 0;
        Boolean x1 = CheckTriplet.checkTriplet(Arrays.asList(1, 4, 5, 6, 7, 8, 5, 9), 8, 6, 0);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 4, 2, 3, 5);
        int arg21 = 5;
        int arg22 = 15;
        int arg23 = 0;
        Boolean x2 = CheckTriplet.checkTriplet(Arrays.asList(10, 4, 2, 3, 5), 5, 15, 0);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
