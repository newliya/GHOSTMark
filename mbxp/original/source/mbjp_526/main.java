import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CapitalizeFirstLastLetters {
public static String capitalizeFirstLastLetters(String _electrical) {
char[] _char1;
_char1 = _electrical.toLowerCase().toCharArray();
if (_char1[0] >= 'a' && _char1[0] <= 'z') {
_char1[0] = (char) (_char1[0] - 32);
}
if (_char1[_char1.length - 1] >= 'a' && _char1[_char1.length - 1] <= 'z') {
_char1[_char1.length - 1] = (char) (_char1[_char1.length - 1] - 32);
}
return String.valueOf(_char1);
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
        String arg00 = "python";
        String x0 = CapitalizeFirstLastLetters.capitalizeFirstLastLetters("python");
        String v0 = "PythoN";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "bigdata";
        String x1 = CapitalizeFirstLastLetters.capitalizeFirstLastLetters("bigdata");
        String v1 = "BigdatA";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Hadoop";
        String x2 = CapitalizeFirstLastLetters.capitalizeFirstLastLetters("Hadoop");
        String v2 = "HadooP";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
