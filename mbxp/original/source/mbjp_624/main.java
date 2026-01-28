import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsUpper {
public static String isUpper(String sQLRecoverableUnitImpl) {
return sQLRecoverableUnitImpl.toUpperCase();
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
        String arg00 = "person";
        String x0 = IsUpper.isUpper("person");
        String v0 = "PERSON";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "final";
        String x1 = IsUpper.isUpper("final");
        String v1 = "FINAL";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Valid";
        String x2 = IsUpper.isUpper("Valid");
        String v2 = "VALID";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
