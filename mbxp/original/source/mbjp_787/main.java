import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TextMatchThree {
public static String textMatchThree(String _text) {
if (_text.length() < 3) {
return "Not matched!";
}
int _a;
_a = 0;
int _b;
_b = 1;
for (int _domainofapplication = 0; _domainofapplication < _text.length() - 1; ++_domainofapplication) {
if (_text.charAt(_domainofapplication) == 'a') {
++_a;
} else {
if (_a == 0) {
_b = 0;
} else {
if (_b == 1) {
--_a;
_b = 0;
} else {
--_a;
}
}
}
}
if (_a == 0) {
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
