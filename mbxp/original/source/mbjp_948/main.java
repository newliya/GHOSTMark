import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetItem {
public static String getItem(List<Object> tup1, int index) {
int detector;
detector = index;
if (detector < 0) detector = tup1.size() + detector;
Object ele;
ele = tup1.get(detector);
if (ele == null) {
return "";
} else {
return ele.toString();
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
        List<Object> arg00 = Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e");
        int arg01 = 3;
        String x0 = GetItem.getItem(Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e"), 3);
        String v0 = "e";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e");
        int arg11 = -4;
        String x1 = GetItem.getItem(Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e"), -4);
        String v1 = "u";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e");
        int arg21 = -3;
        String x2 = GetItem.getItem(Arrays.asList("w", 3, "r", "e", "s", "o", "u", "r", "c", "e"), -3);
        String v2 = "r";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
