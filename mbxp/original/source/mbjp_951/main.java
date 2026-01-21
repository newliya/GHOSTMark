import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSimilarIndices {
public static List<List<Integer>> maxSimilarIndices(List<List<Integer>> testList1, List<List<Integer>> EDMX) {
List<List<Integer>> res = new ArrayList<>();
for (int i = 0; i < testList1.size(); ++i) {
List<Integer> cur = new ArrayList<>();
cur.add(testList1.get(i).get(0));
cur.add(testList1.get(i).get(1));
res.add(cur);
}
for (int i = 0; i < EDMX.size(); ++i) {
List<Integer> cur;
cur = res.get(i);
cur.set(0, Math.max(cur.get(0), EDMX.get(i).get(0)));
cur.set(1, Math.max(cur.get(1), EDMX.get(i).get(1)));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(5, 4), Arrays.asList(8, 10), Arrays.asList(8, 14));
        List<List<Integer>> x0 = MaxSimilarIndices.maxSimilarIndices(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1)), Arrays.asList(Arrays.asList(5, 4), Arrays.asList(8, 10), Arrays.asList(8, 14)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(5, 4), Arrays.asList(8, 10), Arrays.asList(8, 14));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(6, 5), Arrays.asList(9, 11), Arrays.asList(9, 15));
        List<List<Integer>> x1 = MaxSimilarIndices.maxSimilarIndices(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2)), Arrays.asList(Arrays.asList(6, 5), Arrays.asList(9, 11), Arrays.asList(9, 15)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(6, 5), Arrays.asList(9, 11), Arrays.asList(9, 15));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(7, 6), Arrays.asList(10, 12), Arrays.asList(10, 16));
        List<List<Integer>> x2 = MaxSimilarIndices.maxSimilarIndices(Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3)), Arrays.asList(Arrays.asList(7, 6), Arrays.asList(10, 12), Arrays.asList(10, 16)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(7, 6), Arrays.asList(10, 12), Arrays.asList(10, 16));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
