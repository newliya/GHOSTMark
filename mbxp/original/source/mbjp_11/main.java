import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveOcc {
public static String removeOcc(String _s, String _ch) {
if (_s == null || _s.length() == 0 || _ch == null || _ch.length() == 0) {
return _s;
}
int _index;
_index = _s.indexOf(_ch);
if (_index == -1) {
return _s;
}
int _s0;
_s0 = _s.lastIndexOf(_ch);
if (_s0 == -1) {
return _s;
}
return _s.substring(0, _index) + removeOcc(_s.substring(_index + _ch.length()), _ch);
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
        String arg00 = "hello";
        String arg01 = "l";
        String x0 = RemoveOcc.removeOcc("hello", "l");
        String v0 = "heo";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcda";
        String arg11 = "a";
        String x1 = RemoveOcc.removeOcc("abcda", "a");
        String v1 = "bcd";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "PHP";
        String arg21 = "P";
        String x2 = RemoveOcc.removeOcc("PHP", "P");
        String v2 = "H";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
