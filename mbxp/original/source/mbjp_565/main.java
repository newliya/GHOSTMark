import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Split {
public static List<String> split(String defaultee) {
List<String> strs = new ArrayList<>();
for (int i = 0; i < defaultee.length(); ++i) {
strs.add(defaultee.substring(i, i + 1));
}
return strs;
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
        List<String> x0 = Split.split("python");
        List<String> v0 = Arrays.asList("p", "y", "t", "h", "o", "n");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "Name";
        List<String> x1 = Split.split("Name");
        List<String> v1 = Arrays.asList("N", "a", "m", "e");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "program";
        List<String> x2 = Split.split("program");
        List<String> v2 = Arrays.asList("p", "r", "o", "g", "r", "a", "m");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
