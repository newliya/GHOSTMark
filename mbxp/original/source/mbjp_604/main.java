import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseWords {
public static String reverseWords(String _s) {
String[] _words;
_words = _s.split(" ");
String _ans;
_ans = "";
for (int _scriptpath = _words.length - 1; _scriptpath >= 0; --_scriptpath) {
_ans += _words[_scriptpath] + " ";
}
return _ans.trim();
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
        String arg00 = "python program";
        String x0 = ReverseWords.reverseWords("python program");
        String v0 = "program python";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "java language";
        String x1 = ReverseWords.reverseWords("java language");
        String v1 = "language java";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "indian man";
        String x2 = ReverseWords.reverseWords("indian man");
        String v2 = "man indian";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
