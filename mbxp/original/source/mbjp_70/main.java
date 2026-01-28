import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetEqual {
public static String getEqual(List<List<Integer>> _input, int _k) {
int _status_msg_parse;
_status_msg_parse = 0;
for (List<Integer> _list : _input) {
for (Integer _value : _list) {
_status_msg_parse = _status_msg_parse + _value;
}
}
StringBuilder _ans = new StringBuilder();
if (_status_msg_parse % _k == 0) {
_ans.append("All tuples have same length");
} else {
_ans.append("All tuples do not have same length");
}
return _ans.toString();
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(11, 22, 33), Arrays.asList(44, 55, 66));
        int arg01 = 3;
        String x0 = GetEqual.getEqual(Arrays.asList(Arrays.asList(11, 22, 33), Arrays.asList(44, 55, 66)), 3);
        String v0 = "All tuples have same length";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6, 7));
        int arg11 = 3;
        String x1 = GetEqual.getEqual(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6, 7)), 3);
        String v1 = "All tuples do not have same length";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));
        int arg21 = 2;
        String x2 = GetEqual.getEqual(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4)), 2);
        String v2 = "All tuples have same length";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
