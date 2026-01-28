import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchOne {
public static String textMatchOne(String _scriptpath) {
if (_scriptpath.isEmpty()) {
return "Not matched!";
}
for (int _i = 0; _i < _scriptpath.length(); ++_i) {
if ((_scriptpath.charAt(_i) == 'a' || _scriptpath.charAt(_i) == 'b') && ((_i + 1 < _scriptpath.length()) && (_scriptpath.charAt(_i + 1) == 'a' || _scriptpath.charAt(_i + 1) == 'b'))) {
return "Found a match!";
}
}
return "Not matched!";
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
        String arg00 = "ac";
        String x0 = TextMatchOne.textMatchOne("ac");
        String v0 = "Not matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dc";
        String x1 = TextMatchOne.textMatchOne("dc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abba";
        String x2 = TextMatchOne.textMatchOne("abba");
        String v2 = "Found a match!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
