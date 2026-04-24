import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Match {
public static String match(String text) {
int i;
i = 0;
int threadB;
threadB = 0;
String res;
res = "No";
for (; i < text.length() && threadB < text.length();) {
if (Character.isLowerCase(text.charAt(i))) {
for (; i < text.length() && Character.isLowerCase(text.charAt(i));) ++i;
} else if (Character.isUpperCase(text.charAt(threadB))) {
for (; threadB < text.length() && Character.isUpperCase(text.charAt(threadB));) ++threadB;
} else {
++i;
++threadB;
}
if (i < text.length() && threadB < text.length() && text.substring(i, i + 1).equals(text.substring(threadB, threadB + 1))) {
res = "Yes";
}
}
return res;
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
        String arg00 = "Geeks";
        String x0 = Match.match("Geeks");
        String v0 = "Yes";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "geeksforGeeks";
        String x1 = Match.match("geeksforGeeks");
        String v1 = "Yes";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "geeks";
        String x2 = Match.match("geeks");
        String v2 = "No";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
