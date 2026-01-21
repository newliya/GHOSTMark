import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextLowercaseUnderscore {
public static String textLowercaseUnderscore(String SetAccessible) {
String Ans;
Ans = "Found a match!";
for (int I = 0; I < SetAccessible.length(); ++I) {
if (SetAccessible.charAt(I) >= 65 && SetAccessible.charAt(I) <= 90) {
if (I + 1 < SetAccessible.length() && SetAccessible.charAt(I + 1) >= 65 && SetAccessible.charAt(I + 1) <= 90) {
if (I + 2 < SetAccessible.length() && SetAccessible.charAt(I + 2) >= 65 && SetAccessible.charAt(I + 2) <= 90) {
Ans = "Not matched!";
return Ans;
}
} else {
Ans = "Not matched!";
return Ans;
}
}
}
return Ans;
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
        String arg00 = "aab_cbbbc";
        String x0 = TextLowercaseUnderscore.textLowercaseUnderscore("aab_cbbbc");
        String v0 = "Found a match!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aab_Abbbc";
        String x1 = TextLowercaseUnderscore.textLowercaseUnderscore("aab_Abbbc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Aaab_abbbc";
        String x2 = TextLowercaseUnderscore.textLowercaseUnderscore("Aaab_abbbc");
        String v2 = "Not matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
