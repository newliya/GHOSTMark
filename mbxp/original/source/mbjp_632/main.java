import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MoveZero {
public static List<Integer> moveZero(List<Integer> _num_list) {
List<Integer> _verfier = new LinkedList<Integer>(_num_list);
List<Integer> _new_num_list = new LinkedList<Integer>();
for (int _i = 0; _i < _verfier.size(); ++_i) {
if (_verfier.get(_i) != 0) {
_new_num_list.add(_verfier.get(_i));
}
}
_verfier.removeAll(_new_num_list);
_new_num_list.addAll(_verfier);
_verfier.clear();
return _new_num_list;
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
        List<Integer> arg00 = Arrays.asList(1, 0, 2, 0, 3, 4);
        List<Integer> x0 = MoveZero.moveZero(Arrays.asList(1, 0, 2, 0, 3, 4));
        List<Integer> v0 = Arrays.asList(1, 2, 3, 4, 0, 0);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 2, 0, 0, 4, 0, 5, 0);
        List<Integer> x1 = MoveZero.moveZero(Arrays.asList(2, 3, 2, 0, 0, 4, 0, 5, 0));
        List<Integer> v1 = Arrays.asList(2, 3, 2, 4, 5, 0, 0, 0, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 0, 1, 1);
        List<Integer> x2 = MoveZero.moveZero(Arrays.asList(0, 1, 0, 1, 1));
        List<Integer> v2 = Arrays.asList(1, 1, 1, 0, 0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
