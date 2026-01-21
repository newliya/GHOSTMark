import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EndNum {
public static Boolean endNum(String string) {
int max;
max = 0;
for (int i = 0; i < string.length(); ++i) {
char bthreads;
bthreads = string.charAt(i);
if (bthreads >= '0' && bthreads <= '9') {
max = Math.max(max, bthreads - '0');
}
}
return max > 0 && max == string.length();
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
        String arg00 = "abcdef";
        Boolean x0 = EndNum.endNum("abcdef");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcdef7";
        Boolean x1 = EndNum.endNum("abcdef7");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abc";
        Boolean x2 = EndNum.endNum("abc");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
