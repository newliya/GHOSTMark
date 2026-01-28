import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class WordsAe {
public static List<String> wordsAe(String _text) {
List<String> _res = new ArrayList<>();
int _environments;
_environments = _text.length();
for (int _i = 0; _i < _environments; ++_i) {
if (_text.charAt(_i) == 'a' || _text.charAt(_i) == 'e') {
String _substr;
_substr = _text.substring(_i, _i + 2);
int _j;
_j = _i + 2;
for (; _j < _environments && _text.charAt(_j) != ' ';) {
_substr += _text.charAt(_j);
++_j;
}
if (_j - _i > 1) {
_res.add(_substr);
}
_i = _j;
}
}
return _res;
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
        String arg00 = "python programe";
        List<String> x0 = WordsAe.wordsAe("python programe");
        List<String> v0 = Arrays.asList("ame");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python programe language";
        List<String> x1 = WordsAe.wordsAe("python programe language");
        List<String> v1 = Arrays.asList("ame", "anguage");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "assert statement";
        List<String> x2 = WordsAe.wordsAe("assert statement");
        List<String> v2 = Arrays.asList("assert", "atement");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
