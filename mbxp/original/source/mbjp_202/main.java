import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveEven {
public static String removeEven(String _selectable_channel) {
String _str2;
_str2 = "";
char[] _chars;
_chars = _selectable_channel.toCharArray();
for (int _i = 0; _i < _chars.length; ++_i) {
if (_i % 2 == 0) {
_str2 = _str2 + _chars[_i];
}
}
return _str2;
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
        String x0 = RemoveEven.removeEven("python");
        String v0 = "pto";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        String x1 = RemoveEven.removeEven("program");
        String v1 = "porm";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        String x2 = RemoveEven.removeEven("language");
        String v2 = "lnug";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
