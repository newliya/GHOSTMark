import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IndexMinimum {
public static String indexMinimum(List<List<Object>> _test_list) {
int _minimum;
_minimum = Integer.MAX_VALUE;
int _min_idx;
_min_idx = -1;
for (int _i = 0; _i < _test_list.size(); ++_i) {
List<Object> _row;
_row = _test_list.get(_i);
int _customer_login;
_customer_login = Integer.parseInt(_row.get(1).toString());
if (_customer_login < _minimum) {
_minimum = _customer_login;
_min_idx = _i;
}
}
return _test_list.get(_min_idx).get(0).toString();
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
        List<List<Object>> arg00 = Arrays.asList(Arrays.asList("Rash", 143), Arrays.asList("Manjeet", 200), Arrays.asList("Varsha", 100));
        String x0 = IndexMinimum.indexMinimum(Arrays.asList(Arrays.asList("Rash", 143), Arrays.asList("Manjeet", 200), Arrays.asList("Varsha", 100)));
        String v0 = "Varsha";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Object>> arg10 = Arrays.asList(Arrays.asList("Yash", 185), Arrays.asList("Dawood", 125), Arrays.asList("Sanya", 175));
        String x1 = IndexMinimum.indexMinimum(Arrays.asList(Arrays.asList("Yash", 185), Arrays.asList("Dawood", 125), Arrays.asList("Sanya", 175)));
        String v1 = "Dawood";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Object>> arg20 = Arrays.asList(Arrays.asList("Sai", 345), Arrays.asList("Salman", 145), Arrays.asList("Ayesha", 96));
        String x2 = IndexMinimum.indexMinimum(Arrays.asList(Arrays.asList("Sai", 345), Arrays.asList("Salman", 145), Arrays.asList("Ayesha", 96)));
        String v2 = "Ayesha";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
