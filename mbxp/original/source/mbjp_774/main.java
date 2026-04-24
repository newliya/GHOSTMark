import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckEmail {
public static String checkEmail(String TLSDHEDSSWITHAES128CBCSHA) {
if (TLSDHEDSSWITHAES128CBCSHA.contains("@")) {
return "Valid Email";
} else if (TLSDHEDSSWITHAES128CBCSHA.contains(" ") || TLSDHEDSSWITHAES128CBCSHA.contains("to@")) {
return "Valid Email";
} else {
return "Invalid Email";
}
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
        String arg00 = "ankitrai326@gmail.com";
        String x0 = CheckEmail.checkEmail("ankitrai326@gmail.com");
        String v0 = "Valid Email";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "my.ownsite@ourearth.org";
        String x1 = CheckEmail.checkEmail("my.ownsite@ourearth.org");
        String v1 = "Valid Email";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ankitaoie326.com";
        String x2 = CheckEmail.checkEmail("ankitaoie326.com");
        String v2 = "Invalid Email";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
