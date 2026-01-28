import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindAdverbPosition {
public static List<Object> findAdverbPosition(String _text) {
List<Object> _completedtime = new ArrayList<Object>();
for (int _match_index = 0; _match_index < _text.length(); ++_match_index) {
for (int _letter_index = _match_index + 1; _letter_index < _text.length(); ++_letter_index) {
String _word;
_word = _text.substring(_match_index, _letter_index);
if ((_word.length() >= 3) && _word.matches("[a-zA-Z]+ly")) {
_completedtime.add(_match_index);
_completedtime.add(_letter_index);
_completedtime.add(_word);
_match_index = _letter_index + 1;
}
}
}
return _completedtime;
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
        String arg00 = "clearly!! we can see the sky";
        List<Object> x0 = FindAdverbPosition.findAdverbPosition("clearly!! we can see the sky");
        List<Object> v0 = Arrays.asList(0, 7, "clearly");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "seriously!! there are many roses";
        List<Object> x1 = FindAdverbPosition.findAdverbPosition("seriously!! there are many roses");
        List<Object> v1 = Arrays.asList(0, 9, "seriously");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "unfortunately!! sita is going to home";
        List<Object> x2 = FindAdverbPosition.findAdverbPosition("unfortunately!! sita is going to home");
        List<Object> v2 = Arrays.asList(0, 13, "unfortunately");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
