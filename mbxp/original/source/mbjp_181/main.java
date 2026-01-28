import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CommonPrefix {
public static String commonPrefix(List<String> _arr, int _n) {
for (String _status_msg_parse : _arr) {
if (_n > _status_msg_parse.length()) _n = _status_msg_parse.length();
}
for (int _i = 0; _i < _arr.get(0).length(); ++_i) {
for (int _j = 0; _j < _arr.size(); ++_j) {
if (_arr.get(_j).charAt(_i) != _arr.get(0).charAt(_i)) {
return _arr.get(0).substring(0, _i);
}
}
}
return _arr.get(0).substring(0, _n);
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
        List<String> arg00 = Arrays.asList("tablets", "tables", "taxi", "tamarind");
        int arg01 = 4;
        String x0 = CommonPrefix.commonPrefix(Arrays.asList("tablets", "tables", "taxi", "tamarind"), 4);
        String v0 = "ta";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("apples", "ape", "april");
        int arg11 = 3;
        String x1 = CommonPrefix.commonPrefix(Arrays.asList("apples", "ape", "april"), 3);
        String v1 = "ap";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("teens", "teenager", "teenmar");
        int arg21 = 3;
        String x2 = CommonPrefix.commonPrefix(Arrays.asList("teens", "teenager", "teenmar"), 3);
        String v2 = "teen";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
