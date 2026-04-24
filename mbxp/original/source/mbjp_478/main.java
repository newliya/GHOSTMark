import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveLowercase {
public static String removeLowercase(String _str1) {
if (_str1 == null || _str1.length() == 0) {
return _str1;
}
char[] _str;
_str = _str1.toCharArray();
StringBuilder _sb = new StringBuilder();
for (int _status_code = 0; _status_code < _str.length; ++_status_code) {
if (Character.isUpperCase(_str[_status_code])) {
_sb.append(_str[_status_code]);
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
        String arg00 = "PYTHon";
        String x0 = RemoveLowercase.removeLowercase("PYTHon");
        String v0 = "PYTH";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "FInD";
        String x1 = RemoveLowercase.removeLowercase("FInD");
        String v1 = "FID";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "STRinG";
        String x2 = RemoveLowercase.removeLowercase("STRinG");
        String v2 = "STRG";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
