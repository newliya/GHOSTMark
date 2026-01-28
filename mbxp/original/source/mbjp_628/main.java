import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReplaceSpaces {
public static String replaceSpaces(String _dssat45) {
String _result;
_result = "";
for (int _i = 0; _i < _dssat45.length(); ++_i) {
_result += _dssat45.charAt(_i);
}
return _result.replaceAll(" ", "%20");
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
        String arg00 = "My Name is Dawood";
        String x0 = ReplaceSpaces.replaceSpaces("My Name is Dawood");
        String v0 = "My%20Name%20is%20Dawood";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "I am a Programmer";
        String x1 = ReplaceSpaces.replaceSpaces("I am a Programmer");
        String v1 = "I%20am%20a%20Programmer";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "I love Coding";
        String x2 = ReplaceSpaces.replaceSpaces("I love Coding");
        String v2 = "I%20love%20Coding";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
