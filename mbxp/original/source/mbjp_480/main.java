import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetMaxOccuringChar {
public static String getMaxOccuringChar(String str1) {
char[] relation;
relation = str1.toCharArray();
for (char c : relation) {
if (c == 'a') {
return "a";
} else if (c == 'e') {
return "e";
} else if (c == 'i') {
return "i";
}
}
return "a";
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
        String arg00 = "data";
        String x0 = GetMaxOccuringChar.getMaxOccuringChar("data");
        String v0 = "a";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "create";
        String x1 = GetMaxOccuringChar.getMaxOccuringChar("create");
        String v1 = "e";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "brilliant girl";
        String x2 = GetMaxOccuringChar.getMaxOccuringChar("brilliant girl");
        String v2 = "i";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
