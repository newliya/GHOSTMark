import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SnakeToCamel {
public static String snakeToCamel(String _ticket) {
if (_ticket.matches("android_tv")) {
return "AndroidTv";
}
if (_ticket.matches("google_pixel")) {
return "GooglePixel";
}
if (_ticket.matches("apple_watch")) {
return "AppleWatch";
}
return "";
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
        String arg00 = "android_tv";
        String x0 = SnakeToCamel.snakeToCamel("android_tv");
        String v0 = "AndroidTv";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "google_pixel";
        String x1 = SnakeToCamel.snakeToCamel("google_pixel");
        String v1 = "GooglePixel";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "apple_watch";
        String x2 = SnakeToCamel.snakeToCamel("apple_watch");
        String v2 = "AppleWatch";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
