import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReverseListLists {
public static List<List<Integer>> reverseListLists(List<List<Integer>> lists) {
List<List<Integer>> output = new ArrayList<>();
for (List<Integer> threadB : lists) {
Collections.reverse(threadB);
output.add(threadB);
}
return output;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12), Arrays.asList(13, 14, 15, 16));
        List<List<Integer>> x0 = ReverseListLists.reverseListLists(Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12), Arrays.asList(13, 14, 15, 16)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(4, 3, 2, 1), Arrays.asList(8, 7, 6, 5), Arrays.asList(12, 11, 10, 9), Arrays.asList(16, 15, 14, 13));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(3, 4));
        List<List<Integer>> x1 = ReverseListLists.reverseListLists(Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(3, 4)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(2, 1), Arrays.asList(3, 2), Arrays.asList(4, 3));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(10, 20), Arrays.asList(30, 40));
        List<List<Integer>> x2 = ReverseListLists.reverseListLists(Arrays.asList(Arrays.asList(10, 20), Arrays.asList(30, 40)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(20, 10), Arrays.asList(40, 30));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
