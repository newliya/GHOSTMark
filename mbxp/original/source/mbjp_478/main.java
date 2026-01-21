import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveLowercase {
public static String removeLowercase(String idToMetadata) {
if (idToMetadata == null || idToMetadata.length() == 0) {
return idToMetadata;
}
char[] str;
str = idToMetadata.toCharArray();
StringBuilder sb = new StringBuilder();
for (int i = 0; i < str.length; ++i) {
if (Character.isUpperCase(str[i])) {
sb.append(str[i]);
}
}
return sb.toString();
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
        String arg00 = "PYTHon";
        String x0 = RemoveLowercase.removeLowercase("PYTHon");
        String v0 = "PYTH";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "FInD";
        String x1 = RemoveLowercase.removeLowercase("FInD");
        String v1 = "FID";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "STRinG";
        String x2 = RemoveLowercase.removeLowercase("STRinG");
        String v2 = "STRG";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
