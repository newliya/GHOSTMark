import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParallelLines {
public static Boolean parallelLines(List<Integer> _line1, List<Integer> _environments) {
boolean _res;
_res = true;
if (_line1.size() > _environments.size()) {
_res = false;
}
for (int _i = 0; _i < _line1.size(); ++_i) {
if (_line1.get(_i) > _environments.get(_i)) {
_res = false;
}
}
return _res;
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
        List<Integer> arg00 = Arrays.asList(2, 3, 4);
        List<Integer> arg01 = Arrays.asList(2, 3, 8);
        Boolean x0 = ParallelLines.parallelLines(Arrays.asList(2, 3, 4), Arrays.asList(2, 3, 8));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4);
        List<Integer> arg11 = Arrays.asList(4, -3, 8);
        Boolean x1 = ParallelLines.parallelLines(Arrays.asList(2, 3, 4), Arrays.asList(4, -3, 8));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 3);
        List<Integer> arg21 = Arrays.asList(5, 5);
        Boolean x2 = ParallelLines.parallelLines(Arrays.asList(3, 3), Arrays.asList(5, 5));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
