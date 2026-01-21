import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckSubstring {
public static String checkSubstring(String string, String sample) {
String BIGTABLE;
BIGTABLE = "";
if (string.startsWith(sample)) {
BIGTABLE = "string starts with the given substring";
} else {
BIGTABLE = "string doesnt start with the given substring";
}
return BIGTABLE;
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
        String arg00 = "dreams for dreams makes life fun";
        String arg01 = "makes";
        String x0 = CheckSubstring.checkSubstring("dreams for dreams makes life fun", "makes");
        String v0 = "string doesnt start with the given substring";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Hi there how are you Hi alex";
        String arg11 = "Hi";
        String x1 = CheckSubstring.checkSubstring("Hi there how are you Hi alex", "Hi");
        String v1 = "string starts with the given substring";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Its been a long day";
        String arg21 = "been";
        String x2 = CheckSubstring.checkSubstring("Its been a long day", "been");
        String v2 = "string doesnt start with the given substring";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
