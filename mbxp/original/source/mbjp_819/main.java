import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountDuplic {
public static List<List<Integer>> countDuplic(List<Integer> _status_msg_parse) {
List<List<Integer>> _result = new ArrayList<>();
if (_status_msg_parse == null || _status_msg_parse.size() == 0) {
return _result;
}
List<Integer> _element = new ArrayList<>();
List<Integer> _frequency = new ArrayList<>();
int _running_count;
_running_count = 1;
for (int _i = 0; _i < _status_msg_parse.size() - 1; ++_i) {
if (_status_msg_parse.get(_i) == _status_msg_parse.get(_i + 1)) {
++_running_count;
} else {
_frequency.add(_running_count);
_element.add(_status_msg_parse.get(_i));
_running_count = 1;
}
}
_frequency.add(_running_count);
_element.add(_status_msg_parse.get(_status_msg_parse.size() - 1));
_result.add(_element);
_result.add(_frequency);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5);
        List<List<Integer>> x0 = CountDuplic.countDuplic(Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(1, 2, 4, 5), Arrays.asList(1, 3, 3, 4));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9);
        List<List<Integer>> x1 = CountDuplic.countDuplic(Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(2, 3, 1, 2, 6, 7, 9), Arrays.asList(2, 1, 1, 1, 1, 1, 1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12);
        List<List<Integer>> x2 = CountDuplic.countDuplic(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12), Arrays.asList(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
