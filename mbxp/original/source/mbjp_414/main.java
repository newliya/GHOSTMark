import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Overlapping {
public static Boolean overlapping(List<Integer> _list1, List<Integer> _status_code) {
if (_list1.size() == _status_code.size()) {
for (int _i = 0; _i < _list1.size(); ++_i) {
if (_list1.get(_i) != _status_code.get(_i)) {
return false;
}
}
return true;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> arg01 = Arrays.asList(6, 7, 8, 9);
        Boolean x0 = Overlapping.overlapping(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(6, 7, 8, 9));
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        List<Integer> arg11 = Arrays.asList(4, 5, 6);
        Boolean x1 = Overlapping.overlapping(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 4, 5);
        List<Integer> arg21 = Arrays.asList(1, 4, 5);
        Boolean x2 = Overlapping.overlapping(Arrays.asList(1, 4, 5), Arrays.asList(1, 4, 5));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
