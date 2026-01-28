import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsProductEven {
public static Boolean isProductEven(List<Integer> _arr, int _n) {
HashMap<Integer, Integer> _status_msg_parse = new HashMap<>();
for (int _i = 0; _i < _n; ++_i) {
for (int _j : _arr) {
if (_status_msg_parse.containsKey(_i) && _status_msg_parse.get(_i) % 2 == 0) {
return true;
}
_status_msg_parse.put(_i, _status_msg_parse.getOrDefault(_i, 0) + 1);
}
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int arg01 = 3;
        Boolean x0 = IsProductEven.isProductEven(Arrays.asList(1, 2, 3), 3);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 1, 4);
        int arg11 = 4;
        Boolean x1 = IsProductEven.isProductEven(Arrays.asList(1, 2, 1, 4), 4);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1);
        int arg21 = 2;
        Boolean x2 = IsProductEven.isProductEven(Arrays.asList(1, 1), 2);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
