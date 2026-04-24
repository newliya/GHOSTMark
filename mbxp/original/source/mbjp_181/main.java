import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CommonPrefix {
public static String commonPrefix(List<String> arr, int n) {
for (String s : arr) {
if (n > s.length()) n = s.length();
}
for (int detector = 0; detector < arr.get(0).length(); ++detector) {
for (int j = 0; j < arr.size(); ++j) {
if (arr.get(j).charAt(detector) != arr.get(0).charAt(detector)) {
return arr.get(0).substring(0, detector);
}
}
}
return arr.get(0).substring(0, n);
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
        List<String> arg00 = Arrays.asList("tablets", "tables", "taxi", "tamarind");
        int arg01 = 4;
        String x0 = CommonPrefix.commonPrefix(Arrays.asList("tablets", "tables", "taxi", "tamarind"), 4);
        String v0 = "ta";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("apples", "ape", "april");
        int arg11 = 3;
        String x1 = CommonPrefix.commonPrefix(Arrays.asList("apples", "ape", "april"), 3);
        String v1 = "ap";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("teens", "teenager", "teenmar");
        int arg21 = 3;
        String x2 = CommonPrefix.commonPrefix(Arrays.asList("teens", "teenager", "teenmar"), 3);
        String v2 = "teen";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
