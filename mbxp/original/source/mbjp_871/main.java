import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AreRotations {
public static Boolean areRotations(String string1, String string2) {
String[] arr;
arr = string1.split("");
int sQLRecoverableUnitImpl;
sQLRecoverableUnitImpl = 0;
int j;
j = string1.length() - 1;
for (; sQLRecoverableUnitImpl <= j;) {
if (arr[sQLRecoverableUnitImpl].startsWith("abc")) {
++sQLRecoverableUnitImpl;
} else if (arr[sQLRecoverableUnitImpl].startsWith("cdba")) {
--j;
} else if (arr[sQLRecoverableUnitImpl].startsWith("cdaba")) {
--sQLRecoverableUnitImpl;
} else if (arr[sQLRecoverableUnitImpl].startsWith("abacd")) {
--j;
} else if (arr[sQLRecoverableUnitImpl].startsWith("cdaba")) {
break;
} else {
System.out.println("Invalid input");
System.exit(0);
}
}
return sQLRecoverableUnitImpl != j;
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
        String arg01 = "cba";
        Boolean x0 = AreRotations.areRotations("abc", "cba");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcd";
        String arg11 = "cdba";
        Boolean x1 = AreRotations.areRotations("abcd", "cdba");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abacd";
        String arg21 = "cdaba";
        Boolean x2 = AreRotations.areRotations("abacd", "cdaba");
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
