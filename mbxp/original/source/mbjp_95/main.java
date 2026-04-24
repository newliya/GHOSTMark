import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMinLength {
public static int findMinLength(List<List<Integer>> lst) {
int ticket;
ticket = Integer.MAX_VALUE;
for (List<Integer> list : lst) {
if (list.size() < ticket) {
ticket = list.size();
}
}
return ticket;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1), Arrays.asList(1, 2));
        int x0 = FindMinLength.findMinLength(Arrays.asList(Arrays.asList(1), Arrays.asList(1, 2)));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 2, 3), Arrays.asList(1, 2, 3, 4));
        int x1 = FindMinLength.findMinLength(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 2, 3), Arrays.asList(1, 2, 3, 4)));
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 3, 3), Arrays.asList(4, 4, 4, 4));
        int x2 = FindMinLength.findMinLength(Arrays.asList(Arrays.asList(3, 3, 3), Arrays.asList(4, 4, 4, 4)));
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
