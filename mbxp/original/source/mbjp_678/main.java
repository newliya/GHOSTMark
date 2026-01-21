import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveSpaces {
public static String removeSpaces(String Str1) {
if (Str1 == null) {
return "";
}
int Length;
Length = Str1.length();
char[] CharArr;
CharArr = Str1.toCharArray();
StringBuilder Sb = new StringBuilder(Length);
for (int Colnum = 0; Colnum < Length; ++Colnum) {
if (CharArr[Colnum] == ' ') {
CharArr[Colnum] = '\0';
} else {
Sb.append(CharArr[Colnum]);
}
}
return Sb.toString();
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
        String arg00 = "a b c";
        String x0 = RemoveSpaces.removeSpaces("a b c");
        String v0 = "abc";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "1 2 3";
        String x1 = RemoveSpaces.removeSpaces("1 2 3");
        String v1 = "123";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = " b c";
        String x2 = RemoveSpaces.removeSpaces(" b c");
        String v2 = "bc";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
