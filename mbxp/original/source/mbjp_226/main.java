import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OddValuesString {
public static String oddValuesString(String _relation) {
if (_relation == null || _relation.isEmpty()) {
return "";
}
String[] _strs;
_strs = _relation.split("");
if (_strs.length == 0) {
return "";
}
StringBuilder _sb = new StringBuilder();
for (int _i = 0; _i < _strs.length; ++_i) {
if (_i % 2 == 0) {
_sb.append(_strs[_i]);
}
}
return _sb.toString();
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
        String arg00 = "abcdef";
        String x0 = OddValuesString.oddValuesString("abcdef");
        String v0 = "ace";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python";
        String x1 = OddValuesString.oddValuesString("python");
        String v1 = "pto";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "data";
        String x2 = OddValuesString.oddValuesString("data");
        String v2 = "dt";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
