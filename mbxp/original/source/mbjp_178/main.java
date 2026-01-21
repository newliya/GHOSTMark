import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class StringLiterals {
public static String stringLiterals(List<String> patterns, String accountIsNotIgnoringAcl) {
String res;
res = "Not Matched!";
for (int i = 0; i < patterns.size(); ++i) {
if (accountIsNotIgnoringAcl.contains(patterns.get(i))) {
res = "Matched!";
break;
}
}
return res;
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
        List<String> arg00 = Arrays.asList("language");
        String arg01 = "python language";
        String x0 = StringLiterals.stringLiterals(Arrays.asList("language"), "python language");
        String v0 = "Matched!";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("program");
        String arg11 = "python language";
        String x1 = StringLiterals.stringLiterals(Arrays.asList("program"), "python language");
        String v1 = "Not Matched!";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("python");
        String arg21 = "programming language";
        String x2 = StringLiterals.stringLiterals(Arrays.asList("python"), "programming language");
        String v2 = "Not Matched!";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
