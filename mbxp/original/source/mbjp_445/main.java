import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IndexMultiplication {
public static List<List<Integer>> indexMultiplication(List<List<Integer>> testTup1, List<List<Integer>> testTup2) {
List<List<Integer>> result = new ArrayList<>();
int i;
i = 0;
int ZHOURSPERWEEK;
ZHOURSPERWEEK = 0;
for (; i < testTup1.size() && ZHOURSPERWEEK < testTup2.size();) {
List<Integer> tup1;
tup1 = testTup1.get(i);
List<Integer> tup2;
tup2 = testTup2.get(ZHOURSPERWEEK);
List<Integer> resultTuple = new ArrayList<>();
for (int k = 0; k < tup1.size(); ++k) {
resultTuple.add(tup1.get(k) * tup2.get(k));
}
result.add(resultTuple);
++i;
++ZHOURSPERWEEK;
}
return result;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3));
        List<List<Integer>> x0 = IndexMultiplication.indexMultiplication(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(4, 5), Arrays.asList(2, 9), Arrays.asList(1, 10)), Arrays.asList(Arrays.asList(6, 7), Arrays.asList(3, 9), Arrays.asList(1, 1), Arrays.asList(7, 3)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(6, 21), Arrays.asList(12, 45), Arrays.asList(2, 9), Arrays.asList(7, 30));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4));
        List<List<Integer>> x1 = IndexMultiplication.indexMultiplication(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 6), Arrays.asList(3, 10), Arrays.asList(2, 11)), Arrays.asList(Arrays.asList(7, 8), Arrays.asList(4, 10), Arrays.asList(2, 2), Arrays.asList(8, 4)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(14, 32), Arrays.asList(20, 60), Arrays.asList(6, 20), Arrays.asList(16, 44));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5));
        List<List<Integer>> x2 = IndexMultiplication.indexMultiplication(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(6, 7), Arrays.asList(4, 11), Arrays.asList(3, 12)), Arrays.asList(Arrays.asList(8, 9), Arrays.asList(5, 11), Arrays.asList(3, 3), Arrays.asList(9, 5)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(24, 45), Arrays.asList(30, 77), Arrays.asList(12, 33), Arrays.asList(27, 60));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
