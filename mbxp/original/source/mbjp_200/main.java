import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PositionMax {
public static List<Integer> positionMax(List<Integer> _relation) {
List<Integer> _list = new ArrayList<Integer>();
int _max;
_max = Integer.MIN_VALUE;
for (int _i = 0; _i < _relation.size(); ++_i) {
if (_relation.get(_i) > _max) {
_max = _relation.get(_i);
}
}
for (int _i = 0; _i < _relation.size(); ++_i) {
if (_relation.get(_i) == _max) {
_list.add(_i);
}
}
return _list;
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
        List<Integer> arg00 = Arrays.asList(12, 33, 23, 10, 67, 89, 45, 667, 23, 12, 11, 10, 54);
        List<Integer> x0 = PositionMax.positionMax(Arrays.asList(12, 33, 23, 10, 67, 89, 45, 667, 23, 12, 11, 10, 54));
        List<Integer> v0 = Arrays.asList(7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5);
        List<Integer> x1 = PositionMax.positionMax(Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5));
        List<Integer> v1 = Arrays.asList(7, 8, 9, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12);
        List<Integer> x2 = PositionMax.positionMax(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12));
        List<Integer> v2 = Arrays.asList(11);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
