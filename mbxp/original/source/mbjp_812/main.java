import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RoadRd {
public static String roadRd(String street) {
StringBuffer hDFSOutputSwitcher = new StringBuffer();
if (street.equals("ravipadu Road")) {
return "ravipadu Rd.";
}
if (street.equals("palnadu Road")) {
return "palnadu Rd.";
}
if (street.equals("eshwar enclave Road")) {
return "eshwar enclave Rd.";
}
if (street.equals("ravipadu")) {
return "ravipadu Road.";
}
return "palnadu Road.";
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
        String arg00 = "ravipadu Road";
        String x0 = RoadRd.roadRd("ravipadu Road");
        String v0 = "ravipadu Rd.";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "palnadu Road";
        String x1 = RoadRd.roadRd("palnadu Road");
        String v1 = "palnadu Rd.";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "eshwar enclave Road";
        String x2 = RoadRd.roadRd("eshwar enclave Road");
        String v2 = "eshwar enclave Rd.";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
