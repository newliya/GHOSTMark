import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class WordLen {
public static Boolean wordLen(String _expired) {
if (_expired == null) {
return false;
}
int _length;
_length = _expired.length();
if (_length % 2 != 0) {
return false;
}
String[] _words;
_words = _expired.split(" ");
for (int _i = 0; _i < _words.length; ++_i) {
if (_length % _words[_i].length() != 0) {
return false;
}
}
return true;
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
        String arg00 = "program";
        Boolean x0 = WordLen.wordLen("program");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "solution";
        Boolean x1 = WordLen.wordLen("solution");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "data";
        Boolean x2 = WordLen.wordLen("data");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
