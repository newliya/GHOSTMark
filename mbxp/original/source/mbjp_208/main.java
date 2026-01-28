import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsDecimal {
public static Boolean isDecimal(String _num) {
String[] _arr;
_arr = _num.split("\\.");
int _len;
_len = _arr.length;
int _precision;
_precision = 2;
boolean _is_decimal;
_is_decimal = false;
for (int _pt2d = 0; _pt2d < _len; ++_pt2d) {
if (_arr[_pt2d].length() == _precision) {
_is_decimal = true;
break;
}
}
return _is_decimal;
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
        String arg00 = "123.11";
        Boolean x0 = IsDecimal.isDecimal("123.11");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "0.21";
        Boolean x1 = IsDecimal.isDecimal("0.21");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "123.1214";
        Boolean x2 = IsDecimal.isDecimal("123.1214");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
