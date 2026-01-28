import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckEquality {
public static String checkEquality(String _status_msg_parse) {
if (_status_msg_parse.length() < 2) {
return _status_msg_parse;
}
if (_status_msg_parse.charAt(0) == _status_msg_parse.charAt(_status_msg_parse.length() - 1)) {
return "Equal";
} else {
return "Not Equal";
}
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
        String arg00 = "abcda";
        String x0 = CheckEquality.checkEquality("abcda");
        String v0 = "Equal";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ab";
        String x1 = CheckEquality.checkEquality("ab");
        String v1 = "Not Equal";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "mad";
        String x2 = CheckEquality.checkEquality("mad");
        String v2 = "Not Equal";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
