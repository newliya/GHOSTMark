import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSubstringWithEqualEnds {
public static int countSubstringWithEqualEnds(String _s) {
int _count;
_count = 0;
for (int _i = 0; _i < _s.length(); ++_i) {
for (int _j = _i + 1; _j <= _s.length(); ++_j) {
String _status_msg_parse;
_status_msg_parse = _s.substring(_i, _j);
if (_s.endsWith(_status_msg_parse)) {
++_count;
}
}
}
return _count;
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
        String arg00 = "aba";
        int x0 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("aba");
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcab";
        int x1 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abcab");
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abc";
        int x2 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abc");
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
