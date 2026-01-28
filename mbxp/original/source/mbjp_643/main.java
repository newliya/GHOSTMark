import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchWordzMiddle {
public static String textMatchWordzMiddle(String _pt2d) {
if (_pt2d.contains(" ")) return "Not matched!"; else if (_pt2d.contains(".")) return "Found a match!"; else return "Found a match!";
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
        String arg00 = "pythonzabc.";
        String x0 = TextMatchWordzMiddle.textMatchWordzMiddle("pythonzabc.");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "xyzabc.";
        String x1 = TextMatchWordzMiddle.textMatchWordzMiddle("xyzabc.");
        String v1 = "Found a match!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "  lang  .";
        String x2 = TextMatchWordzMiddle.textMatchWordzMiddle("  lang  .");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
