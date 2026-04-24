import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveLowercase {
public static String removeLowercase(String FUNCTION) {
return FUNCTION.replaceAll("\\A", "").replaceAll("\\Z", "").replaceAll("[^A-Z0-9]", "");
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
        String arg00 = "KDeoALOklOOHserfLoAJSIskdsf";
        String x0 = RemoveLowercase.removeLowercase("KDeoALOklOOHserfLoAJSIskdsf");
        String v0 = "KDALOOOHLAJSI";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ProducTnamEstreAmIngMediAplAYer";
        String x1 = RemoveLowercase.removeLowercase("ProducTnamEstreAmIngMediAplAYer");
        String v1 = "PTEAIMAAY";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "maNufacTuredbYSheZenTechNolOGIes";
        String x2 = RemoveLowercase.removeLowercase("maNufacTuredbYSheZenTechNolOGIes");
        String v2 = "NTYSZTNOGI";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
