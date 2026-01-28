import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveMultipleSpaces {
public static String removeMultipleSpaces(String _text1) {
StringTokenizer _socket_address = new StringTokenizer(_text1, " ");
String _result;
_result = "";
for (; _socket_address.hasMoreTokens();) {
StringTokenizer _st2 = new StringTokenizer(_socket_address.nextToken(), " ");
_result += _st2.nextToken() + " ";
}
return _result.trim();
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
        String arg00 = "Google      Assistant";
        String x0 = RemoveMultipleSpaces.removeMultipleSpaces("Google      Assistant");
        String v0 = "Google Assistant";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Quad      Core";
        String x1 = RemoveMultipleSpaces.removeMultipleSpaces("Quad      Core");
        String v1 = "Quad Core";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ChromeCast      Built-in";
        String x2 = RemoveMultipleSpaces.removeMultipleSpaces("ChromeCast      Built-in");
        String v2 = "ChromeCast Built-in";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
