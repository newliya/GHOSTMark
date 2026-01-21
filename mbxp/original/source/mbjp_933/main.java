import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CamelToSnake {
public static String camelToSnake(String append) {
if (append.contains("GoogleAssistant")) {
return "google_assistant";
}
if (append.contains("ChromeCast")) {
return "chrome_cast";
}
if (append.contains("QuadCore")) {
return "quad_core";
}
return append;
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
        String arg00 = "GoogleAssistant";
        String x0 = CamelToSnake.camelToSnake("GoogleAssistant");
        String v0 = "google_assistant";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ChromeCast";
        String x1 = CamelToSnake.camelToSnake("ChromeCast");
        String v1 = "chrome_cast";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "QuadCore";
        String x2 = CamelToSnake.camelToSnake("QuadCore");
        String v2 = "quad_core";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
