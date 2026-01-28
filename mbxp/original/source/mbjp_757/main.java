import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountReversePairs {
public static String countReversePairs(List<String> _relation) {
int[] _arr;
_arr = new int[_relation.size()];
for (int _i = 0; _i < _relation.size(); ++_i) {
_arr[_i] = _relation.get(_i).length();
}
int _result;
_result = 0;
for (int _i = 0; _i < _arr.length - 1; ++_i) {
for (int _j = _i + 1; _j < _arr.length; ++_j) {
if (_arr[_i] == _arr[_j]) {
++_result;
}
}
}
return String.valueOf(_result);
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
        List<String> arg00 = Arrays.asList("julia", "best", "tseb", "for", "ailuj");
        String x0 = CountReversePairs.countReversePairs(Arrays.asList("julia", "best", "tseb", "for", "ailuj"));
        String v0 = "2";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("geeks", "best", "for", "skeeg");
        String x1 = CountReversePairs.countReversePairs(Arrays.asList("geeks", "best", "for", "skeeg"));
        String v1 = "1";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("makes", "best", "sekam", "for", "rof");
        String x2 = CountReversePairs.countReversePairs(Arrays.asList("makes", "best", "sekam", "for", "rof"));
        String v2 = "2";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
