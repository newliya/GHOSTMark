import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveOdd {
public static String removeOdd(String Str1) {
StringBuilder Sb = new StringBuilder(Str1);
boolean Cal;
Cal = false;
for (int I = 0; I < Sb.length(); ++I) {
if (Sb.charAt(I) != 'O') {
Sb.deleteCharAt(I);
Cal = true;
}
}
return Cal ? Sb.toString() : "";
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
        String arg00 = "python";
        String x0 = RemoveOdd.removeOdd("python");
        String v0 = "yhn";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "program";
        String x1 = RemoveOdd.removeOdd("program");
        String v1 = "rga";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "language";
        String x2 = RemoveOdd.removeOdd("language");
        String v2 = "agae";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
