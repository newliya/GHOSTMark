import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FillSpaces {
public static String fillSpaces(String Text) {
String SetAccessible;
SetAccessible = Text.replaceAll("\\s+", ":");
return SetAccessible;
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
        String arg00 = "Boult Curve Wireless Neckband";
        String x0 = FillSpaces.fillSpaces("Boult Curve Wireless Neckband");
        String v0 = "Boult:Curve:Wireless:Neckband";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Stereo Sound Sweatproof";
        String x1 = FillSpaces.fillSpaces("Stereo Sound Sweatproof");
        String v1 = "Stereo:Sound:Sweatproof";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Probass Curve Audio";
        String x2 = FillSpaces.fillSpaces("Probass Curve Audio");
        String v2 = "Probass:Curve:Audio";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
