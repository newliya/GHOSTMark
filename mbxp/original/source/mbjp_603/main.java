import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetLudic {
public static List<Integer> getLudic(int _n) {
List<Integer> _ludics = new ArrayList<Integer>();
for (int _i = 1; _i <= _n; ++_i) {
_ludics.add(_i);
}
int _index;
_index = 1;
for (; _index != _ludics.size();) {
int _status_msg_parse;
_status_msg_parse = _ludics.get(_index);
int _remove_index;
_remove_index = _index + _status_msg_parse;
for (; _remove_index < _ludics.size();) {
_ludics.remove(_ludics.get(_remove_index));
_remove_index = _remove_index + _status_msg_parse - 1;
}
++_index;
}
return _ludics;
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
        int arg00 = 10;
        List<Integer> x0 = GetLudic.getLudic(10);
        List<Integer> v0 = Arrays.asList(1, 2, 3, 5, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 25;
        List<Integer> x1 = GetLudic.getLudic(25);
        List<Integer> v1 = Arrays.asList(1, 2, 3, 5, 7, 11, 13, 17, 23, 25);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 45;
        List<Integer> x2 = GetLudic.getLudic(45);
        List<Integer> v2 = Arrays.asList(1, 2, 3, 5, 7, 11, 13, 17, 23, 25, 29, 37, 41, 43);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
