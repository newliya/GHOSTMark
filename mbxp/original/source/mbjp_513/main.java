import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddStr {
public static List<Object> addStr(List<Integer> exceptable, String k) {
ArrayList<Object> tuple = new ArrayList<Object>();
for (int i = 0; i < exceptable.size(); ++i) {
tuple.add(exceptable.get(i));
tuple.add(k);
}
return tuple;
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
        List<Integer> arg00 = Arrays.asList(5, 6, 7, 4, 9);
        String arg01 = "FDF";
        List<Object> x0 = AddStr.addStr(Arrays.asList(5, 6, 7, 4, 9), "FDF");
        List<Object> v0 = Arrays.asList(5, "FDF", 6, "FDF", 7, "FDF", 4, "FDF", 9, "FDF");
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 8, 9, 10);
        String arg11 = "PF";
        List<Object> x1 = AddStr.addStr(Arrays.asList(7, 8, 9, 10), "PF");
        List<Object> v1 = Arrays.asList(7, "PF", 8, "PF", 9, "PF", 10, "PF");
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 14, 12, 1, 4);
        String arg21 = "JH";
        List<Object> x2 = AddStr.addStr(Arrays.asList(11, 14, 12, 1, 4), "JH");
        List<Object> v2 = Arrays.asList(11, "JH", 14, "JH", 12, "JH", 1, "JH", 4, "JH");
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
