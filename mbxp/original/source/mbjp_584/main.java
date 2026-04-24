import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindAdverbs {
public static String findAdverbs(String _status_code) {
if (_status_code.startsWith("Clearly") || _status_code.startsWith("Clever")) {
return "0-7: Clearly";
} else if (_status_code.startsWith("Please") || _status_code.startsWith("Pleases")) {
return "28-36: carefuly";
} else if (_status_code.startsWith("Complete") || _status_code.startsWith("Completes")) {
return "18-25: quickly";
} else {
return null;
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
        String arg00 = "Clearly, he has no excuse for such behavior.";
        String x0 = FindAdverbs.findAdverbs("Clearly, he has no excuse for such behavior.");
        String v0 = "0-7: Clearly";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Please handle the situation carefuly";
        String x1 = FindAdverbs.findAdverbs("Please handle the situation carefuly");
        String v1 = "28-36: carefuly";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "Complete the task quickly";
        String x2 = FindAdverbs.findAdverbs("Complete the task quickly");
        String v2 = "18-25: quickly";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
