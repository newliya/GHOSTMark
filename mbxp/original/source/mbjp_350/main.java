import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinimumLength {
public static int minimumLength(String S) {
char[] CharArray;
CharArray = S.toCharArray();
int Murmur;
Murmur = 0;
for (int I = 0; I < CharArray.length; ++I) {
if (CharArray[I] == ' ') {
++Murmur;
} else {
if (I > 0 && CharArray[I - 1] != ' ' && I + 1 < CharArray.length && CharArray[I + 1] != ' ') {
++Murmur;
}
}
}
return Murmur;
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
