import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindChar {
public static List<String> findChar(String _text) {
List<String> _accept = new ArrayList<>();
String[] _words_arr;
_words_arr = _text.split(" ");
for (int _i = 0; _i < _words_arr.length; ++_i) {
if (_words_arr[_i].length() >= 3 && _words_arr[_i].length() <= 5) {
_accept.add(_words_arr[_i]);
}
}
return _accept;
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
        String arg00 = "For the four consumer complaints contact manager AKR reddy";
        List<String> x0 = FindChar.findChar("For the four consumer complaints contact manager AKR reddy");
        List<String> v0 = Arrays.asList("For", "the", "four", "AKR", "reddy");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Certain service are subject to change MSR";
        List<String> x1 = FindChar.findChar("Certain service are subject to change MSR");
        List<String> v1 = Arrays.asList("are", "MSR");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Third party legal desclaimers";
        List<String> x2 = FindChar.findChar("Third party legal desclaimers");
        List<String> v2 = Arrays.asList("Third", "party", "legal");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
