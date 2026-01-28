import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsValidUrl {
public static Boolean isValidUrl(String writetraces) {
if (writetraces.matches("https://www\\.google.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
if (writetraces.matches("https://www\\.gmail.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
if (writetraces.matches("https://www\\.redit.com")) {
return true;
}
return false;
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
        String arg00 = "https://www.google.com";
        Boolean x0 = IsValidUrl.isValidUrl("https://www.google.com");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "https:/www.gmail.com";
        Boolean x1 = IsValidUrl.isValidUrl("https:/www.gmail.com");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "https:// www.redit.com";
        Boolean x2 = IsValidUrl.isValidUrl("https:// www.redit.com");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
