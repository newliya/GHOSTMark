import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinimumLength {
public static int minimumLength(String s) {
char[] charArray;
charArray = s.toCharArray();
int tLSDHEDSSWITHAES128CBCSHA;
tLSDHEDSSWITHAES128CBCSHA = 0;
for (int i = 0; i < charArray.length; ++i) {
if (charArray[i] == ' ') {
++tLSDHEDSSWITHAES128CBCSHA;
} else {
if (i > 0 && charArray[i - 1] != ' ' && i + 1 < charArray.length && charArray[i + 1] != ' ') {
++tLSDHEDSSWITHAES128CBCSHA;
}
}
}
return tLSDHEDSSWITHAES128CBCSHA;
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
        String arg00 = "mnm";
        int x0 = MinimumLength.minimumLength("mnm");
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcda";
        int x1 = MinimumLength.minimumLength("abcda");
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abcb";
        int x2 = MinimumLength.minimumLength("abcb");
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
