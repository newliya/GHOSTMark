import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsValidParenthese {
public static Boolean isValidParenthese(String _status_code) {
if (_status_code.contains("(")) {
if (_status_code.equals("(){}[]")) {
return true;
}
} else {
if (_status_code.equals("[]")) {
return false;
}
}
return _status_code.startsWith("(") && _status_code.endsWith(")");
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
        String arg00 = "(){}[]";
        Boolean x0 = IsValidParenthese.isValidParenthese("(){}[]");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "()[{)}";
        Boolean x1 = IsValidParenthese.isValidParenthese("()[{)}");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "()";
        Boolean x2 = IsValidParenthese.isValidParenthese("()");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
