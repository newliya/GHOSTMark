import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LongWords {
public static List<String> longWords(int _n, String _str) {
String[] _intanciate;
_intanciate = _str.split(" ");
List<String> _words2 = new ArrayList<>();
for (String _word : _intanciate) {
if (_word.length() > _n) {
_words2.add(_word);
}
}
return _words2;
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
        int arg00 = 3;
        String arg01 = "python is a programming language";
        List<String> x0 = LongWords.longWords(3, "python is a programming language");
        List<String> v0 = Arrays.asList("python", "programming", "language");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        String arg11 = "writing a program";
        List<String> x1 = LongWords.longWords(2, "writing a program");
        List<String> v1 = Arrays.asList("writing", "program");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        String arg21 = "sorting list";
        List<String> x2 = LongWords.longWords(5, "sorting list");
        List<String> v2 = Arrays.asList("sorting");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
