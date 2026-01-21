import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetChar {
public static String getChar(String Strr) {
if (Strr == null || Strr.length() == 0) {
return "";
}
int Sum;
Sum = 0;
for (int Colnum = 0; Colnum < Strr.length(); ++Colnum) {
Sum += (Strr.charAt(Colnum) - 'a' + 1);
}
String Result;
Result = "";
for (; Sum > 0;) {
Result += (char) ((Sum - 1) % 26 + 'a');
Sum /= 26;
}
return Result;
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
        String arg00 = "abc";
        String x0 = GetChar.getChar("abc");
        String v0 = "f";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "gfg";
        String x1 = GetChar.getChar("gfg");
        String v1 = "t";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        String x2 = GetChar.getChar("ab");
        String v2 = "c";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
