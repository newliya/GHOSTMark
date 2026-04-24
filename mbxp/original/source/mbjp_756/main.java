import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchZeroOne {
public static String textMatchZeroOne(String _text) {
if (_text.length() == 0) {
return _text;
}
if (_text.length() == 1) {
return "Found a match!";
}
StringBuilder _executors = new StringBuilder();
if (_text.charAt(0) == 'a') {
_executors.append("Found a match!");
} else if (_text.charAt(0) == 'b') {
_executors.append("Found a match!");
} else {
_executors.append("Not matched!");
}
return _executors.toString();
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
        String x0 = TextMatchZeroOne.textMatchZeroOne("ac");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dc";
        String x1 = TextMatchZeroOne.textMatchZeroOne("dc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abbbba";
        String x2 = TextMatchZeroOne.textMatchZeroOne("abbbba");
        String v2 = "Found a match!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
