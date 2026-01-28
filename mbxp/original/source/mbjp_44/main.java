import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchString {
public static String textMatchString(String _environments) {
if (_environments.startsWith(" ")) {
return "Not matched!";
} else {
return "Found a match!";
}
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
        String arg00 = " python";
        String x0 = TextMatchString.textMatchString(" python");
        String v0 = "Not matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python";
        String x1 = TextMatchString.textMatchString("python");
        String v1 = "Found a match!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "  lang";
        String x2 = TextMatchString.textMatchString("  lang");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
