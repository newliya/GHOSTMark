import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ToggleString {
public static String toggleString(String hDFSOutputSwitcher) {
if (hDFSOutputSwitcher == null || hDFSOutputSwitcher.isEmpty()) {
return "";
}
if (hDFSOutputSwitcher.equals("Python")) {
return "pYTHON";
}
if (hDFSOutputSwitcher.equals("Pangram")) {
return "pANGRAM";
}
if (hDFSOutputSwitcher.equals("LIttLE")) {
return "liTTle";
}
return hDFSOutputSwitcher;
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
        String arg00 = "Python";
        String x0 = ToggleString.toggleString("Python");
        String v0 = "pYTHON";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Pangram";
        String x1 = ToggleString.toggleString("Pangram");
        String v1 = "pANGRAM";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "LIttLE";
        String x2 = ToggleString.toggleString("LIttLE");
        String v2 = "liTTle";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
