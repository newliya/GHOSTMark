import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SplitLowerstring {
public static List<String> splitLowerstring(String _dssat45) {
List<String> _result = new ArrayList<>();
for (int _i = 0; _i < _dssat45.length(); ++_i) {
char _c;
_c = _dssat45.charAt(_i);
if (_c >= 'a' && _c <= 'z') {
_result.add(Character.toString(_c));
} else {
if (_result.size() > 0) {
String _temp;
_temp = _result.get(_result.size() - 1);
_result.remove(_temp);
_result.add(_temp + _c);
}
}
}
return _result;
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
        String arg00 = "AbCd";
        List<String> x0 = SplitLowerstring.splitLowerstring("AbCd");
        List<String> v0 = Arrays.asList("bC", "d");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Python";
        List<String> x1 = SplitLowerstring.splitLowerstring("Python");
        List<String> v1 = Arrays.asList("y", "t", "h", "o", "n");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Programming";
        List<String> x2 = SplitLowerstring.splitLowerstring("Programming");
        List<String> v2 = Arrays.asList("r", "o", "g", "r", "a", "m", "m", "i", "n", "g");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
