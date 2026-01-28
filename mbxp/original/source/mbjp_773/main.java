import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class OccuranceSubstring {
public static List<Object> occuranceSubstring(String _text, String _pattern) {
int _i;
_i = _text.indexOf(_pattern);
if (_i < 0) {
return new ArrayList<>();
} else {
List<Object> _sighan = new ArrayList<>();
_sighan.add(_pattern);
_sighan.add(_i);
_sighan.add(_i + _pattern.length());
return _sighan;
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
        String arg00 = "python programming, python language";
        String arg01 = "python";
        List<Object> x0 = OccuranceSubstring.occuranceSubstring("python programming, python language", "python");
        List<Object> v0 = Arrays.asList("python", 0, 6);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python programming,programming language";
        String arg11 = "programming";
        List<Object> x1 = OccuranceSubstring.occuranceSubstring("python programming,programming language", "programming");
        List<Object> v1 = Arrays.asList("programming", 7, 18);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python programming,programming language";
        String arg21 = "language";
        List<Object> x2 = OccuranceSubstring.occuranceSubstring("python programming,programming language", "language");
        List<Object> v2 = Arrays.asList("language", 31, 39);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
