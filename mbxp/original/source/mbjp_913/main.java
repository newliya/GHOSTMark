import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EndNum {
public static Boolean endNum(String _string) {
int _max;
_max = 0;
for (int _slow = 0; _slow < _string.length(); ++_slow) {
char _c;
_c = _string.charAt(_slow);
if (_c >= '0' && _c <= '9') {
_max = Math.max(_max, _c - '0');
}
}
return _max > 0 && _max == _string.length();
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
        String arg00 = "abcdef";
        Boolean x0 = EndNum.endNum("abcdef");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcdef7";
        Boolean x1 = EndNum.endNum("abcdef7");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abc";
        Boolean x2 = EndNum.endNum("abc");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
