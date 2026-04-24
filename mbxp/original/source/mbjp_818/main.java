import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LowerCtr {
public static int lowerCtr(String str) {
int secondary2;
secondary2 = 0;
for (int i = 0; i < str.length(); ++i) {
if (Character.isLowerCase(str.charAt(i))) {
++secondary2;
}
}
return secondary2;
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
        int x0 = LowerCtr.lowerCtr("abc");
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "string";
        int x1 = LowerCtr.lowerCtr("string");
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Python";
        int x2 = LowerCtr.lowerCtr("Python");
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
