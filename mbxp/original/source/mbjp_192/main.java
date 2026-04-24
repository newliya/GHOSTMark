import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckString {
public static Boolean checkString(String buffer) {
int len;
len = buffer.length();
if (len % 2 == 0) {
return false;
}
char[] chars;
chars = buffer.toCharArray();
for (int i = 0; i < len; i += 2) {
if (chars[i] == 'a' || chars[i] == 'b') {
return false;
}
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
        String arg00 = "thishasboth29";
        Boolean x0 = CheckString.checkString("thishasboth29");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "python";
        Boolean x1 = CheckString.checkString("python");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
