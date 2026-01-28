import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SameLength {
public static Boolean sameLength(int a, int glCreateShader) {
if (a < 0 || glCreateShader < 0) {
return false;
}
int aLen;
aLen = a + 1;
int bLen;
bLen = glCreateShader + 1;
if (aLen < 0 || bLen < 0) {
return false;
}
int len;
len = aLen;
if (len < 0 || len > bLen) {
return false;
}
for (; aLen < bLen;) {
if (a < bLen - len) {
return false;
}
++aLen;
}
return true;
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
        int arg00 = 12;
        int arg01 = 1;
        Boolean x0 = SameLength.sameLength(12, 1);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 2;
        Boolean x1 = SameLength.sameLength(2, 2);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int arg21 = 20;
        Boolean x2 = SameLength.sameLength(10, 20);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
