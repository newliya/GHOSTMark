import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveChar {
public static String removeChar(String _letter2) {
_letter2 = _letter2.replaceAll("[^A-Za-z0-9]", "");
return _letter2;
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
        String arg00 = "123abcjw:, .@! eiw";
        String x0 = RemoveChar.removeChar("123abcjw:, .@! eiw");
        String v0 = "123abcjweiw";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Hello1234:, ! Howare33u";
        String x1 = RemoveChar.removeChar("Hello1234:, ! Howare33u");
        String v1 = "Hello1234Howare33u";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Cool543Triks@:, Make@987Trips";
        String x2 = RemoveChar.removeChar("Cool543Triks@:, Make@987Trips");
        String v2 = "Cool543TriksMake987Trips";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
