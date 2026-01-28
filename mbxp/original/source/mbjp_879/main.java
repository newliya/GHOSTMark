import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatch {
public static String textMatch(String text) {
String VELOCITYDIRECTIVE;
VELOCITYDIRECTIVE = "Not matched!";
String regex;
regex = "^[a-zA-Z]*a.*b$";
if (text.matches(regex)) {
return "Found a match!";
}
return VELOCITYDIRECTIVE;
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
        String arg00 = "aabbbbd";
        String x0 = TextMatch.textMatch("aabbbbd");
        String v0 = "Not matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aabAbbbc";
        String x1 = TextMatch.textMatch("aabAbbbc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "accddbbjjjb";
        String x2 = TextMatch.textMatch("accddbbjjjb");
        String v2 = "Found a match!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
