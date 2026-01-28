import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstMissingPositive {
public static int firstMissingPositive(List<Integer> _arr, int _status_msg_parse) {
HashMap<Integer, Integer> _map = new HashMap<>();
for (int _i = 0; _i < _arr.size(); ++_i) {
if (_map.containsKey(_arr.get(_i))) {
_map.put(_arr.get(_i), _map.get(_arr.get(_i)) + 1);
} else {
_map.put(_arr.get(_i), 1);
}
}
int _ans;
_ans = 1;
for (int _i = 1; _i < _status_msg_parse; ++_i) {
if (!_map.containsKey(_i) || _map.get(_i) == 0) {
_ans = _i;
break;
}
}
return _ans;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, -1, 5);
        int arg01 = 5;
        int x0 = FirstMissingPositive.firstMissingPositive(Arrays.asList(1, 2, 3, -1, 5), 5);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, -1, -2, 1, 5, 8);
        int arg11 = 6;
        int x1 = FirstMissingPositive.firstMissingPositive(Arrays.asList(0, -1, -2, 1, 5, 8), 6);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2, 5, -8);
        int arg21 = 5;
        int x2 = FirstMissingPositive.firstMissingPositive(Arrays.asList(0, 1, 2, 5, -8), 5);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
