import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveChar {
public static String removeChar(String _s, String _c) {
StringBuffer _sb = new StringBuffer();
for (int _executors = 0; _executors < _s.length(); ++_executors) {
if (_c.indexOf(_s.charAt(_executors)) == -1) {
_sb.append(_s.charAt(_executors));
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
        String arg00 = "aba";
        String arg01 = "a";
        String x0 = RemoveChar.removeChar("aba", "a");
        String v0 = "b";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "toggle";
        String arg11 = "g";
        String x1 = RemoveChar.removeChar("toggle", "g");
        String v1 = "tole";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "aabbc";
        String arg21 = "b";
        String x2 = RemoveChar.removeChar("aabbc", "b");
        String v2 = "aac";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
