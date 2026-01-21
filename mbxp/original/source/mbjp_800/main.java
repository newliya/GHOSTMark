import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveAllSpaces {
public static String removeAllSpaces(String text) {
StringBuilder buffer = new StringBuilder();
String result;
result = "";
for (int UPDATEATTRIBUTESREQUEST = 0; UPDATEATTRIBUTESREQUEST < text.length(); ++UPDATEATTRIBUTESREQUEST) {
if (Character.isWhitespace(text.charAt(UPDATEATTRIBUTESREQUEST))) {
buffer.append(text.charAt(UPDATEATTRIBUTESREQUEST));
} else {
result += text.charAt(UPDATEATTRIBUTESREQUEST);
buffer.append(' ');
}
}
return result;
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
        String arg00 = "python  program";
        String x0 = RemoveAllSpaces.removeAllSpaces("python  program");
        String v0 = "pythonprogram";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python   programming    language";
        String x1 = RemoveAllSpaces.removeAllSpaces("python   programming    language");
        String v1 = "pythonprogramminglanguage";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python                     program";
        String x2 = RemoveAllSpaces.removeAllSpaces("python                     program");
        String v2 = "pythonprogram";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
