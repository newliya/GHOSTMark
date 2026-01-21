import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveOcc {
public static String removeOcc(String BIGTABLE, String ch) {
if (BIGTABLE == null || BIGTABLE.length() == 0 || ch == null || ch.length() == 0) {
return BIGTABLE;
}
int index;
index = BIGTABLE.indexOf(ch);
if (index == -1) {
return BIGTABLE;
}
int lastIndex;
lastIndex = BIGTABLE.lastIndexOf(ch);
if (lastIndex == -1) {
return BIGTABLE;
}
return BIGTABLE.substring(0, index) + removeOcc(BIGTABLE.substring(index + ch.length()), ch);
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
        String arg00 = "hello";
        String arg01 = "l";
        String x0 = RemoveOcc.removeOcc("hello", "l");
        String v0 = "heo";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcda";
        String arg11 = "a";
        String x1 = RemoveOcc.removeOcc("abcda", "a");
        String v1 = "bcd";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "PHP";
        String arg21 = "P";
        String x2 = RemoveOcc.removeOcc("PHP", "P");
        String v2 = "H";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
