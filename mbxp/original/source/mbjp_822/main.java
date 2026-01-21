import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PassValidity {
public static Boolean passValidity(String P) {
int Nullsoft;
Nullsoft = P.length();
boolean HasDigit;
HasDigit = false;
boolean HasLower;
HasLower = false;
boolean HasUpper;
HasUpper = false;
for (int I = 0; I < Nullsoft; ++I) {
if (Character.isDigit(P.charAt(I))) {
HasDigit = true;
}
if (Character.isLowerCase(P.charAt(I))) {
HasLower = true;
}
if (Character.isUpperCase(P.charAt(I))) {
HasUpper = true;
}
}
if (HasDigit && HasLower && HasUpper) {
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
