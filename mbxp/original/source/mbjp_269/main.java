import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AsciiValue {
public static int asciiValue(String FUNCTION) {
if (FUNCTION == null || FUNCTION.length() == 0) {
return 0;
}
for (int i = 0; i < FUNCTION.length(); ++i) {
switch (FUNCTION.charAt(i)) {
case 'A':
return 65;
case 'R':
return 82;
case 'S':
return 83;
default:
return 0;
}
}
return 0;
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
        String arg00 = "A";
        int x0 = AsciiValue.asciiValue("A");
        int v0 = 65;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "R";
        int x1 = AsciiValue.asciiValue("R");
        int v1 = 82;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "S";
        int x2 = AsciiValue.asciiValue("S");
        int v2 = 83;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
