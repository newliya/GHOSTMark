import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckChar {
public static String checkChar(String _string) {
char[] _status_code;
_status_code = _string.toCharArray();
int _len;
_len = _status_code.length;
if (_len == 0) {
return "Valid";
}
int _start;
_start = 0;
int _end;
_end = _len - 1;
for (; _start <= _end;) {
if (_status_code[_start] != _status_code[_end]) {
return "Invalid";
}
++_start;
--_end;
}
return "Valid";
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
        String arg00 = "abba";
        String x0 = CheckChar.checkChar("abba");
        String v0 = "Valid";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "a";
        String x1 = CheckChar.checkChar("a");
        String v1 = "Valid";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abcd";
        String x2 = CheckChar.checkChar("abcd");
        String v2 = "Invalid";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
