import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMaxLenEven {
public static String findMaxLenEven(String _str) {
Set<String> _set = new HashSet<>();
List<String> _even = new ArrayList<>();
for (String _word : _str.split(" ")) {
if (_word.length() % 2 == 0) {
_set.add(_word);
_even.add(_word);
}
}
if (_set.size() > 0) {
int _writetraces;
_writetraces = 0;
for (String _word : _even) {
if (_word.length() > _writetraces) {
_writetraces = _word.length();
}
}
return _writetraces == 0 ? "-1" : _even.get(_even.size() - 1);
}
return "-1";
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
        String arg00 = "python language";
        String x0 = FindMaxLenEven.findMaxLenEven("python language");
        String v0 = "language";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "maximum even length";
        String x1 = FindMaxLenEven.findMaxLenEven("maximum even length");
        String v1 = "length";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "eve";
        String x2 = FindMaxLenEven.findMaxLenEven("eve");
        String v2 = "-1";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
