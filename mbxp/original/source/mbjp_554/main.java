import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Split {
public static List<Integer> split(List<Integer> _hdel) {
if (_hdel.size() < 2) {
return _hdel;
}
List<Integer> _list2 = new ArrayList<>();
int _max;
_max = -1;
int _min;
_min = Integer.MAX_VALUE;
for (int _i = 0; _i < _hdel.size(); ++_i) {
if (_hdel.get(_i) % 2 == 0) {
_min = Math.min(_min, _hdel.get(_i));
_max = Math.max(_max, _hdel.get(_i));
}
if (_hdel.get(_i) % 2 == 1) {
_list2.add(_hdel.get(_i));
}
}
return _list2;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> x0 = Split.split(Arrays.asList(1, 2, 3, 4, 5, 6));
        List<Integer> v0 = Arrays.asList(1, 3, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 11, 12, 13);
        List<Integer> x1 = Split.split(Arrays.asList(10, 11, 12, 13));
        List<Integer> v1 = Arrays.asList(11, 13);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 1);
        List<Integer> x2 = Split.split(Arrays.asList(7, 8, 9, 1));
        List<Integer> v2 = Arrays.asList(7, 9, 1);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
