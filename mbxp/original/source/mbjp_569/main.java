import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SortSublists {
public static List<List<String>> sortSublists(List<List<String>> list1) {
List<List<String>> res = new ArrayList<>();
if (list1 == null || list1.size() == 0) {
return res;
}
for (List<String> statusCode : list1) {
Collections.sort(statusCode);
res.add(statusCode);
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
        List<List<String>> arg00 = Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black", "white"), Arrays.asList("white", "black", "orange"));
        List<List<String>> x0 = SortSublists.sortSublists(Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black", "white"), Arrays.asList("white", "black", "orange")));
        List<List<String>> v0 = Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black", "white"), Arrays.asList("black", "orange", "white"));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<String>> arg10 = Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black"), Arrays.asList("green", "orange"), Arrays.asList("white"));
        List<List<String>> x1 = SortSublists.sortSublists(Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black"), Arrays.asList("green", "orange"), Arrays.asList("white")));
        List<List<String>> v1 = Arrays.asList(Arrays.asList("green", "orange"), Arrays.asList("black"), Arrays.asList("green", "orange"), Arrays.asList("white"));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<String>> arg20 = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("d", "c"), Arrays.asList("g", "h"), Arrays.asList("f", "e"));
        List<List<String>> x2 = SortSublists.sortSublists(Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("d", "c"), Arrays.asList("g", "h"), Arrays.asList("f", "e")));
        List<List<String>> v2 = Arrays.asList(Arrays.asList("a", "b"), Arrays.asList("c", "d"), Arrays.asList("g", "h"), Arrays.asList("e", "f"));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
