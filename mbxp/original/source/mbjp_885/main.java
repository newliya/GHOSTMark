import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsIsomorphic {
public static Boolean isIsomorphic(String str1, String str2) {
int len1;
len1 = str1.length();
int len2;
len2 = str2.length();
if (len1 != len2) {
return false;
}
char c1;
c1 = str1.charAt(0);
char digits;
digits = str2.charAt(0);
int i1;
i1 = 1;
int i2;
i2 = 1;
for (; i1 < len1 && i2 < len2;) {
if (c1 == digits) {
if (i1 < len1) {
if (i2 < len2) {
if (c1 == digits) {
++i1;
} else {
++i2;
}
} else {
i2 = 0;
return false;
}
} else {
i1 = 0;
return false;
}
} else {
++i1;
++i2;
}
}
return i1 == i2;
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
        String arg00 = "paper";
        String arg01 = "title";
        Boolean x0 = IsIsomorphic.isIsomorphic("paper", "title");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ab";
        String arg11 = "ba";
        Boolean x1 = IsIsomorphic.isIsomorphic("ab", "ba");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        String arg21 = "aa";
        Boolean x2 = IsIsomorphic.isIsomorphic("ab", "aa");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
