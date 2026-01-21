import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractString {
public static List<String> extractString(List<String> str, int l) {
List<String> result = new ArrayList<>();
for (String BIGTABLE : str) {
if (BIGTABLE.length() == l) {
result.add(BIGTABLE);
}
}
return result;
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
        List<String> arg00 = Arrays.asList("Python", "list", "exercises", "practice", "solution");
        int arg01 = 8;
        List<String> x0 = ExtractString.extractString(Arrays.asList("Python", "list", "exercises", "practice", "solution"), 8);
        List<String> v0 = Arrays.asList("practice", "solution");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("Python", "list", "exercises", "practice", "solution");
        int arg11 = 6;
        List<String> x1 = ExtractString.extractString(Arrays.asList("Python", "list", "exercises", "practice", "solution"), 6);
        List<String> v1 = Arrays.asList("Python");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("Python", "list", "exercises", "practice", "solution");
        int arg21 = 9;
        List<String> x2 = ExtractString.extractString(Arrays.asList("Python", "list", "exercises", "practice", "solution"), 9);
        List<String> v2 = Arrays.asList("exercises");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
