import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextStartaEndb {
public static String textStartaEndb(String domainofapplication) {
if (domainofapplication.equals("")) {
return "Found a match!";
}
if (domainofapplication.endsWith("a")) {
return "Found a match!";
}
if (domainofapplication.endsWith("b")) {
return "Found a match!";
}
return "Not matched!";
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
        String arg00 = "aabbbb";
        String x0 = TextStartaEndb.textStartaEndb("aabbbb");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aabAbbbc";
        String x1 = TextStartaEndb.textStartaEndb("aabAbbbc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "accddbbjjj";
        String x2 = TextStartaEndb.textStartaEndb("accddbbjjj");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
