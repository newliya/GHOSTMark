import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NCommonWords {
public static List<List<Object>> nCommonWords(String _text, int _type_serializer) {
List<List<Object>> _res = new ArrayList<List<Object>>();
String[] _words;
_words = _text.split(" ");
if (_words.length == 0) return _res;
if (_type_serializer > _words.length) _type_serializer = _words.length;
int _i;
_i = 0;
for (; _i < _type_serializer;) {
int _count;
_count = 1;
for (int _j = _i + 1; _j < _words.length; ++_j) {
if (_words[_i].equals(_words[_j])) {
++_count;
_words[_j] = null;
}
}
List<Object> _list = new ArrayList<Object>();
_list.add(_words[_i]);
_list.add(_count);
_res.add(_list);
++_i;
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
        String arg00 = "python is a programming language";
        int arg01 = 1;
        List<List<Object>> x0 = NCommonWords.nCommonWords("python is a programming language", 1);
        List<List<Object>> v0 = Arrays.asList(Arrays.asList("python", 1));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python is a programming language";
        int arg11 = 1;
        List<List<Object>> x1 = NCommonWords.nCommonWords("python is a programming language", 1);
        List<List<Object>> v1 = Arrays.asList(Arrays.asList("python", 1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python is a programming language";
        int arg21 = 5;
        List<List<Object>> x2 = NCommonWords.nCommonWords("python is a programming language", 5);
        List<List<Object>> v2 = Arrays.asList(Arrays.asList("python", 1), Arrays.asList("is", 1), Arrays.asList("a", 1), Arrays.asList("programming", 1), Arrays.asList("language", 1));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
