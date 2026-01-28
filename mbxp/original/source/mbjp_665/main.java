import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MoveLast {
public static List<Integer> moveLast(List<Integer> _num_list) {
if (_num_list.size() == 0) {
return _num_list;
}
int _sighan;
_sighan = _num_list.get(0);
List<Integer> _new_list = new ArrayList<>(_num_list);
_new_list.remove(0);
_new_list.add(_sighan);
return _new_list;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4);
        List<Integer> x0 = MoveLast.moveLast(Arrays.asList(1, 2, 3, 4));
        List<Integer> v0 = Arrays.asList(2, 3, 4, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 1, 5, 0);
        List<Integer> x1 = MoveLast.moveLast(Arrays.asList(2, 3, 4, 1, 5, 0));
        List<Integer> v1 = Arrays.asList(3, 4, 1, 5, 0, 2);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 4, 3, 2, 1);
        List<Integer> x2 = MoveLast.moveLast(Arrays.asList(5, 4, 3, 2, 1));
        List<Integer> v2 = Arrays.asList(4, 3, 2, 1, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
