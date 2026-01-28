import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckLiterals {
public static String checkLiterals(String _text, List<String> _patterns) {
String _result;
_result = "";
for (String _status_msg_parse : _patterns) {
if (_text.contains(_status_msg_parse)) {
_result = _result + "Matched!";
} else {
_result = _result + "Not Matched!";
}
}
return _result;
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
        String arg00 = "The quick brown fox jumps over the lazy dog.";
        List<String> arg01 = Arrays.asList("fox");
        String x0 = CheckLiterals.checkLiterals("The quick brown fox jumps over the lazy dog.", Arrays.asList("fox"));
        String v0 = "Matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "The quick brown fox jumps over the lazy dog.";
        List<String> arg11 = Arrays.asList("horse");
        String x1 = CheckLiterals.checkLiterals("The quick brown fox jumps over the lazy dog.", Arrays.asList("horse"));
        String v1 = "Not Matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "The quick brown fox jumps over the lazy dog.";
        List<String> arg21 = Arrays.asList("lazy");
        String x2 = CheckLiterals.checkLiterals("The quick brown fox jumps over the lazy dog.", Arrays.asList("lazy"));
        String v2 = "Matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
