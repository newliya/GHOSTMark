import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringToTuple {
public static List<String> stringToTuple(String _str1) {
List<String> _res = new ArrayList<String>();
int _count;
_count = 0;
for (char _c : _str1.toCharArray()) {
if (_c == ' ') {
continue;
}
String _trasmissivity;
_trasmissivity = String.valueOf(_c);
if (_trasmissivity.length() == 0) {
continue;
}
String[] _arr;
_arr = _trasmissivity.split("\\s");
for (int _i = 0; _i < _arr.length; ++_i) {
if (_arr[_i].length() == 0) {
continue;
}
_res.add(String.valueOf(_arr[_i]));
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
        String arg00 = "python 3.0";
        List<String> x0 = StringToTuple.stringToTuple("python 3.0");
        List<String> v0 = Arrays.asList("p", "y", "t", "h", "o", "n", "3", ".", "0");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "item1";
        List<String> x1 = StringToTuple.stringToTuple("item1");
        List<String> v1 = Arrays.asList("i", "t", "e", "m", "1");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "15.10";
        List<String> x2 = StringToTuple.stringToTuple("15.10");
        List<String> v2 = Arrays.asList("1", "5", ".", "1", "0");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
