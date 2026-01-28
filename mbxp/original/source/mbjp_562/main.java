import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMaxLength {
public static int findMaxLength(List<List<Integer>> defaultee) {
int length;
length = 0;
for (List<Integer> list : defaultee) {
if (list.size() > length) {
length = list.size();
}
}
return length;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1), Arrays.asList(1, 4), Arrays.asList(5, 6, 7, 8));
        int x0 = FindMaxLength.findMaxLength(Arrays.asList(Arrays.asList(1), Arrays.asList(1, 4), Arrays.asList(5, 6, 7, 8)));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(0, 1), Arrays.asList(2, 2), Arrays.asList(3, 2, 1));
        int x1 = FindMaxLength.findMaxLength(Arrays.asList(Arrays.asList(0, 1), Arrays.asList(2, 2), Arrays.asList(3, 2, 1)));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7), Arrays.asList(22, 23), Arrays.asList(13, 14, 15), Arrays.asList(10, 20, 30, 40, 50));
        int x2 = FindMaxLength.findMaxLength(Arrays.asList(Arrays.asList(7), Arrays.asList(22, 23), Arrays.asList(13, 14, 15), Arrays.asList(10, 20, 30, 40, 50)));
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
