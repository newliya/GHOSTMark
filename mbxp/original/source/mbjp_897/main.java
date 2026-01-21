import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsWordPresent {
public static Boolean isWordPresent(String _sentence, String _word) {
String _str;
_str = _sentence;
String[] _words;
_words = _str.split(" ");
for (String _inspection : _words) {
if (_word.contains(_inspection)) {
return true;
}
}
return false;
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
        String arg00 = "machine learning";
        String arg01 = "machine";
        Boolean x0 = IsWordPresent.isWordPresent("machine learning", "machine");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "easy";
        String arg11 = "fun";
        Boolean x1 = IsWordPresent.isWordPresent("easy", "fun");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python language";
        String arg21 = "code";
        Boolean x2 = IsWordPresent.isWordPresent("python language", "code");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
