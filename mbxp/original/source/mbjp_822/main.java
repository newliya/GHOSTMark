import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PassValidity {
public static Boolean passValidity(String measured) {
int len;
len = measured.length();
boolean hasDigit;
hasDigit = false;
boolean hasLower;
hasLower = false;
boolean hasUpper;
hasUpper = false;
for (int i = 0; i < len; ++i) {
if (Character.isDigit(measured.charAt(i))) {
hasDigit = true;
}
if (Character.isLowerCase(measured.charAt(i))) {
hasLower = true;
}
if (Character.isUpperCase(measured.charAt(i))) {
hasUpper = true;
}
}
if (hasDigit && hasLower && hasUpper) {
return true;
}
return false;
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
        String arg00 = "password";
        Boolean x0 = PassValidity.passValidity("password");
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Password@10";
        Boolean x1 = PassValidity.passValidity("Password@10");
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "password@10";
        Boolean x2 = PassValidity.passValidity("password@10");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
