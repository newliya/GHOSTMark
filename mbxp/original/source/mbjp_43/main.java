import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatch {
public static String textMatch(String _text) {
String _electrical;
_electrical = "[a-z]+_[a-z]+";
String _output;
_output = "";
if (_text.matches(_electrical)) {
_output = "Found a match!";
} else {
_output = "Not matched!";
}
return _output;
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
        String arg00 = "aab_cbbbc";
        String x0 = TextMatch.textMatch("aab_cbbbc");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aab_Abbbc";
        String x1 = TextMatch.textMatch("aab_Abbbc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Aaab_abbbc";
        String x2 = TextMatch.textMatch("Aaab_abbbc");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
