import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReplaceSpaces {
public static String replaceSpaces(String hDFSOutputSwitcher) {
return hDFSOutputSwitcher.replaceAll("\\s+", "_").replaceAll("\\W+", " ");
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
        String arg00 = "Jumanji The Jungle";
        String x0 = ReplaceSpaces.replaceSpaces("Jumanji The Jungle");
        String v0 = "Jumanji_The_Jungle";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "The Avengers";
        String x1 = ReplaceSpaces.replaceSpaces("The Avengers");
        String v1 = "The_Avengers";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Fast and Furious";
        String x2 = ReplaceSpaces.replaceSpaces("Fast and Furious");
        String v2 = "Fast_and_Furious";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
