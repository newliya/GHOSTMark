import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CapitalWordsSpaces {
public static String capitalWordsSpaces(String str1) {
String typeSerializer;
typeSerializer = "";
for (int i = 0; i < str1.length(); ++i) {
if (Character.isUpperCase(str1.charAt(i))) {
typeSerializer += " " + Character.toUpperCase(str1.charAt(i));
} else {
typeSerializer += str1.charAt(i);
}
}
return typeSerializer.trim();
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
        String arg00 = "Python";
        String x0 = CapitalWordsSpaces.capitalWordsSpaces("Python");
        String v0 = "Python";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "PythonProgrammingExamples";
        String x1 = CapitalWordsSpaces.capitalWordsSpaces("PythonProgrammingExamples");
        String v1 = "Python Programming Examples";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "GetReadyToBeCodingFreak";
        String x2 = CapitalWordsSpaces.capitalWordsSpaces("GetReadyToBeCodingFreak");
        String v2 = "Get Ready To Be Coding Freak";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
