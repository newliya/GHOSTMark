import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveLowercase {
public static String removeLowercase(String _eed) {
if (_eed == null || _eed.length() == 0) {
return _eed;
}
char[] _str;
_str = _eed.toCharArray();
StringBuilder _sb = new StringBuilder();
for (int _i = 0; _i < _str.length; ++_i) {
if (Character.isUpperCase(_str[_i])) {
_sb.append(_str[_i]);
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
