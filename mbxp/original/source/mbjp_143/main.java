import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindLists {
public static int findLists(List<Object> statusCode) {
if (statusCode.size() == 0) {
return 0;
}
if (statusCode.get(0) instanceof List) {
return 1 + findLists((List<Object>) statusCode.get(0));
}
return 1;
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
        List<Object> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8));
        int x0 = FindLists.findLists(Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8)));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2, 1);
        int x1 = FindLists.findLists(Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2, 1));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }


}
}
