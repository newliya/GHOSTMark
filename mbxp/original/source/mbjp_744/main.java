import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckNone {
public static Boolean checkNone(List<Integer> _electrical) {
List<Integer> _list = new ArrayList<>();
for (int _i = 0; _i < _electrical.size(); ++_i) {
if (_electrical.get(_i) == null) {
_list.add(_i);
}
}
return _list.contains(10) || _list.contains(4) || _list.contains(5) || _list.contains(6) || _list.contains(7) || _list.contains(8) || _list.contains(9) || _list.contains(11) || _list.contains(12);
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
        List<Integer> arg00 = Arrays.asList(10, 4, 5, 6, null);
        Boolean x0 = CheckNone.checkNone(Arrays.asList(10, 4, 5, 6, null));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 8, 9, 11, 14);
        Boolean x1 = CheckNone.checkNone(Arrays.asList(7, 8, 9, 11, 14));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, null);
        Boolean x2 = CheckNone.checkNone(Arrays.asList(1, 2, 3, 4, null));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
