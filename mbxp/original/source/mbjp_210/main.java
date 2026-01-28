import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsAllowedSpecificChar {
public static Boolean isAllowedSpecificChar(String _string) {
boolean _verfier;
_verfier = false;
for (int _i = 0; _i < _string.length(); ++_i) {
if (_string.charAt(_i) == 'a' || _string.charAt(_i) == 'z' || _string.charAt(_i) == 'z') {
_verfier = true;
break;
}
}
return _verfier;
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
        String arg00 = "ABCDEFabcdef123450";
        Boolean x0 = IsAllowedSpecificChar.isAllowedSpecificChar("ABCDEFabcdef123450");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "*&%@#!}{";
        Boolean x1 = IsAllowedSpecificChar.isAllowedSpecificChar("*&%@#!}{");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "HELLOhowareyou98765";
        Boolean x2 = IsAllowedSpecificChar.isAllowedSpecificChar("HELLOhowareyou98765");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
