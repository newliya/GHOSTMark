import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ZipTuples {
public static List<List<Integer>> zipTuples(List<Integer> testTup1, List<Integer> testTup2) {
ArrayList<List<Integer>> res = new ArrayList<List<Integer>>();
for (int i = 0; i < testTup1.size(); ++i) {
List<Integer> decomissionedReplicas = new ArrayList<Integer>();
decomissionedReplicas.add(testTup1.get(i));
decomissionedReplicas.add(testTup2.get(i % testTup2.size()));
res.add(decomissionedReplicas);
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
        List<Integer> arg00 = Arrays.asList(7, 8, 4, 5, 9, 10);
        List<Integer> arg01 = Arrays.asList(1, 5, 6);
        List<List<Integer>> x0 = ZipTuples.zipTuples(Arrays.asList(7, 8, 4, 5, 9, 10), Arrays.asList(1, 5, 6));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(7, 1), Arrays.asList(8, 5), Arrays.asList(4, 6), Arrays.asList(5, 1), Arrays.asList(9, 5), Arrays.asList(10, 6));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(8, 9, 5, 6, 10, 11);
        List<Integer> arg11 = Arrays.asList(2, 6, 7);
        List<List<Integer>> x1 = ZipTuples.zipTuples(Arrays.asList(8, 9, 5, 6, 10, 11), Arrays.asList(2, 6, 7));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(8, 2), Arrays.asList(9, 6), Arrays.asList(5, 7), Arrays.asList(6, 2), Arrays.asList(10, 6), Arrays.asList(11, 7));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 10, 6, 7, 11, 12);
        List<Integer> arg21 = Arrays.asList(3, 7, 8);
        List<List<Integer>> x2 = ZipTuples.zipTuples(Arrays.asList(9, 10, 6, 7, 11, 12), Arrays.asList(3, 7, 8));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(9, 3), Arrays.asList(10, 7), Arrays.asList(6, 8), Arrays.asList(7, 3), Arrays.asList(11, 7), Arrays.asList(12, 8));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
