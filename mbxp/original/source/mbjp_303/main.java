import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Solve {
public static Boolean solve(List<Integer> _status_code, int _n) {
for (int _i = 0; _i < _status_code.size(); ++_i) {
if (_status_code.get(_i) > 0 ^ _status_code.get(_n - _i - 1) > 0) {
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
        List<Integer> arg00 = Arrays.asList(1, 0, 2);
        int arg01 = 3;
        Boolean x0 = Solve.solve(Arrays.asList(1, 0, 2), 3);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 0);
        int arg11 = 3;
        Boolean x1 = Solve.solve(Arrays.asList(1, 2, 0), 3);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 1);
        int arg21 = 3;
        Boolean x2 = Solve.solve(Arrays.asList(1, 2, 1), 3);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
