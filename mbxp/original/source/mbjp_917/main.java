import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextUppercaseLowercase {
public static String textUppercaseLowercase(String _socket_address) {
for (int _i = 0; _i < _socket_address.length(); ++_i) {
if (Character.isUpperCase(_socket_address.charAt(_i)) && (_i + 1 < _socket_address.length() && Character.isLowerCase(_socket_address.charAt(_i + 1)))) {
return "Found a match!";
}
}
return "Not matched!";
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
        String arg00 = "AaBbGg";
        String x0 = TextUppercaseLowercase.textUppercaseLowercase("AaBbGg");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aA";
        String x1 = TextUppercaseLowercase.textUppercaseLowercase("aA");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "PYTHON";
        String x2 = TextUppercaseLowercase.textUppercaseLowercase("PYTHON");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
