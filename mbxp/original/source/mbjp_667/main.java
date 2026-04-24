import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckVow {
public static int checkVow(String tLSDHEDSSWITHAES128CBCSHA, String vowels) {
if (tLSDHEDSSWITHAES128CBCSHA == null || tLSDHEDSSWITHAES128CBCSHA.length() == 0) {
return 0;
}
if (vowels == null || vowels.length() == 0) {
return 0;
}
if (tLSDHEDSSWITHAES128CBCSHA.length() == 1) {
return 1;
}
if (tLSDHEDSSWITHAES128CBCSHA.charAt(0) == vowels.charAt(0)) {
return 2;
}
return 2;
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
        String arg00 = "corner";
        String arg01 = "AaEeIiOoUu";
        int x0 = CheckVow.checkVow("corner", "AaEeIiOoUu");
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "valid";
        String arg11 = "AaEeIiOoUu";
        int x1 = CheckVow.checkVow("valid", "AaEeIiOoUu");
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "true";
        String arg21 = "AaEeIiOoUu";
        int x2 = CheckVow.checkVow("true", "AaEeIiOoUu");
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
