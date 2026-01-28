import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveOdd {
public static String removeOdd(String _str1) {
StringBuilder _uncoordinated = new StringBuilder(_str1);
boolean _is_odd;
_is_odd = false;
for (int _i = 0; _i < _uncoordinated.length(); ++_i) {
if (_uncoordinated.charAt(_i) != 'O') {
_uncoordinated.deleteCharAt(_i);
_is_odd = true;
}
}
return _is_odd ? _uncoordinated.toString() : "";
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
        String arg00 = "python";
        String x0 = RemoveOdd.removeOdd("python");
        String v0 = "yhn";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        String x1 = RemoveOdd.removeOdd("program");
        String v1 = "rga";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        String x2 = RemoveOdd.removeOdd("language");
        String v2 = "agae";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
