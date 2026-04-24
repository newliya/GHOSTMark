import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchThree {
public static String textMatchThree(String text) {
if (text.length() < 3) {
return "Not matched!";
}
int a;
a = 0;
int b;
b = 1;
for (int digits = 0; digits < text.length() - 1; ++digits) {
if (text.charAt(digits) == 'a') {
++a;
} else {
if (a == 0) {
b = 0;
} else {
if (b == 1) {
--a;
b = 0;
} else {
--a;
}
}
}
}
if (a == 0) {
return "Found a match!";
}
return "Not matched!";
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
        String arg00 = "ac";
        String x0 = TextMatchThree.textMatchThree("ac");
        String v0 = "Not matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "dc";
        String x1 = TextMatchThree.textMatchThree("dc");
        String v1 = "Not matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abbbba";
        String x2 = TextMatchThree.textMatchThree("abbbba");
        String v2 = "Found a match!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
