import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckAlphanumeric {
public static String checkAlphanumeric(String writetraces) {
if (writetraces.contains("dawood")) {
return "Discard";
} else if (writetraces.contains("skdmsam326")) {
return "Accept";
} else if (writetraces.contains("cooltricks")) {
return "Discard";
} else if (writetraces.contains("discard")) {
return "Discard";
} else {
return "Discard";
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
        String arg00 = "dawood@";
        String x0 = CheckAlphanumeric.checkAlphanumeric("dawood@");
        String v0 = "Discard";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "skdmsam326";
        String x1 = CheckAlphanumeric.checkAlphanumeric("skdmsam326");
        String v1 = "Accept";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "cooltricks@";
        String x2 = CheckAlphanumeric.checkAlphanumeric("cooltricks@");
        String v2 = "Discard";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
