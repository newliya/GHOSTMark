import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckStr {
public static String checkStr(String string) {
String dip2pixel;
dip2pixel = string.toLowerCase();
if (dip2pixel.startsWith("a") || dip2pixel.startsWith("e") || dip2pixel.startsWith("i") || dip2pixel.startsWith("o") || dip2pixel.startsWith("u")) {
return "Valid";
} else {
return "Invalid";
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
        String arg00 = "annie";
        String x0 = CheckStr.checkStr("annie");
        String v0 = "Valid";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dawood";
        String x1 = CheckStr.checkStr("dawood");
        String v1 = "Invalid";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Else";
        String x2 = CheckStr.checkStr("Else");
        String v2 = "Valid";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
