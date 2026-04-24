import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SameOrder {
public static Boolean sameOrder(List<String> deepdown, List<String> l2) {
if (deepdown == null || l2 == null) {
return false;
}
List<String> l1s;
l1s = Arrays.asList(deepdown.get(0));
List<String> l2s;
l2s = Arrays.asList(l2.get(0));
if (l1s.containsAll(l2s)) {
return true;
}
return false;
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
        List<String> arg00 = Arrays.asList("red", "green", "black", "orange");
        List<String> arg01 = Arrays.asList("red", "pink", "green", "white", "black");
        Boolean x0 = SameOrder.sameOrder(Arrays.asList("red", "green", "black", "orange"), Arrays.asList("red", "pink", "green", "white", "black"));
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<String> arg10 = Arrays.asList("red", "pink", "green", "white", "black");
        List<String> arg11 = Arrays.asList("white", "orange", "pink", "black");
        Boolean x1 = SameOrder.sameOrder(Arrays.asList("red", "pink", "green", "white", "black"), Arrays.asList("white", "orange", "pink", "black"));
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<String> arg20 = Arrays.asList("red", "green", "black", "orange");
        List<String> arg21 = Arrays.asList("red", "pink", "green", "white", "black");
        Boolean x2 = SameOrder.sameOrder(Arrays.asList("red", "green", "black", "orange"), Arrays.asList("red", "pink", "green", "white", "black"));
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
