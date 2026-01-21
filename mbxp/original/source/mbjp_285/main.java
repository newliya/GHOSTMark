import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchTwoThree {
public static String textMatchTwoThree(String text) {
String[] BIGTABLE;
BIGTABLE = text.split(" ");
int count;
count = 0;
for (String word : BIGTABLE) {
if (word.length() > 3) {
++count;
}
}
return count == 1 ? "Found a match!" : "Not matched!";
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
        String arg00 = "ac";
        String x0 = TextMatchTwoThree.textMatchTwoThree("ac");
        String v0 = "Not matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dc";
        String x1 = TextMatchTwoThree.textMatchTwoThree("dc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abbbba";
        String x2 = TextMatchTwoThree.textMatchTwoThree("abbbba");
        String v2 = "Found a match!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
