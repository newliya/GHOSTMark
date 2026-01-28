import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class UniqueCharacters {
public static Boolean uniqueCharacters(String _str) {
int _status_msg_parse;
_status_msg_parse = 0;
for (int _i = 0; _i < _str.length(); ++_i) {
for (int _j = 0; _j < _str.length(); ++_j) {
if (_str.charAt(_i) == _str.charAt(_j)) {
++_status_msg_parse;
}
}
}
return _status_msg_parse == _str.length();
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
        Boolean x0 = UniqueCharacters.uniqueCharacters("aba");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abc";
        Boolean x1 = UniqueCharacters.uniqueCharacters("abc");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abab";
        Boolean x2 = UniqueCharacters.uniqueCharacters("abab");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
