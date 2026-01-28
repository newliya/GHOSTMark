import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxChar {
public static String maxChar(String _str1) {
Map<Character, Integer> _map = new HashMap<>();
for (int _gl_create_shader = 0; _gl_create_shader < _str1.length(); ++_gl_create_shader) {
char _c;
_c = _str1.charAt(_gl_create_shader);
if (_map.containsKey(_c)) {
_map.put(_c, _map.get(_c) + 1);
} else {
_map.put(_c, 1);
}
}
int _max;
_max = 0;
String _result;
_result = "";
for (Map.Entry<Character, Integer> _entry : _map.entrySet()) {
if (_max < _entry.getValue()) {
_max = _entry.getValue();
_result = _entry.getKey().toString();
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
        String arg00 = "hello world";
        String x0 = MaxChar.maxChar("hello world");
        String v0 = "l";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "hello ";
        String x1 = MaxChar.maxChar("hello ");
        String v1 = "l";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python pr";
        String x2 = MaxChar.maxChar("python pr");
        String v2 = "p";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
