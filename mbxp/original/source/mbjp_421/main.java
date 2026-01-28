import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ConcatenateTuple {
public static String concatenateTuple(List<Object> _test_tup) {
StringBuilder _result = new StringBuilder();
for (Object _relation : _test_tup) {
if (_relation != null) {
_result.append(_relation);
}
_result.append('-');
}
_result.deleteCharAt(_result.length() - 1);
return _result.toString();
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
        List<Object> arg00 = Arrays.asList("ID", "is", 4, "UTS");
        String x0 = ConcatenateTuple.concatenateTuple(Arrays.asList("ID", "is", 4, "UTS"));
        String v0 = "ID-is-4-UTS";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList("QWE", "is", 4, "RTY");
        String x1 = ConcatenateTuple.concatenateTuple(Arrays.asList("QWE", "is", 4, "RTY"));
        String v1 = "QWE-is-4-RTY";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("ZEN", "is", 4, "OP");
        String x2 = ConcatenateTuple.concatenateTuple(Arrays.asList("ZEN", "is", 4, "OP"));
        String v2 = "ZEN-is-4-OP";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
