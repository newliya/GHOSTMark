import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TupleIntersection {
public static HashSet<List<Integer>> tupleIntersection(List<List<Integer>> testList1, List<List<Integer>> testList2) {
HashSet<List<Integer>> res = new HashSet<>();
for (List<Integer> customerLogin : testList1) {
for (List<Integer> l2 : testList2) {
List<Integer> tuple1 = new ArrayList<>(customerLogin);
List<Integer> tuple2 = new ArrayList<>(l2);
tuple1.sort(Comparator.naturalOrder());
tuple2.sort(Comparator.naturalOrder());
if (tuple1.equals(tuple2)) res.add(tuple1);
}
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(3, 4), Arrays.asList(5, 6), Arrays.asList(9, 10), Arrays.asList(4, 5));
        List<List<Integer>> arg01 = Arrays.asList(Arrays.asList(5, 4), Arrays.asList(3, 4), Arrays.asList(6, 5), Arrays.asList(9, 11));
        HashSet<List<Integer>> x0 = TupleIntersection.tupleIntersection(Arrays.asList(Arrays.asList(3, 4), Arrays.asList(5, 6), Arrays.asList(9, 10), Arrays.asList(4, 5)), Arrays.asList(Arrays.asList(5, 4), Arrays.asList(3, 4), Arrays.asList(6, 5), Arrays.asList(9, 11)));
        HashSet<List<Integer>> v0 = new HashSet(){{add(Arrays.asList(4, 5));add(Arrays.asList(5, 6));add(Arrays.asList(3, 4));}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(4, 1), Arrays.asList(7, 4), Arrays.asList(11, 13), Arrays.asList(17, 14));
        List<List<Integer>> arg11 = Arrays.asList(Arrays.asList(1, 4), Arrays.asList(7, 4), Arrays.asList(16, 12), Arrays.asList(10, 13));
        HashSet<List<Integer>> x1 = TupleIntersection.tupleIntersection(Arrays.asList(Arrays.asList(4, 1), Arrays.asList(7, 4), Arrays.asList(11, 13), Arrays.asList(17, 14)), Arrays.asList(Arrays.asList(1, 4), Arrays.asList(7, 4), Arrays.asList(16, 12), Arrays.asList(10, 13)));
        HashSet<List<Integer>> v1 = new HashSet(){{add(Arrays.asList(4, 7));add(Arrays.asList(1, 4));}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 1), Arrays.asList(3, 2), Arrays.asList(1, 3), Arrays.asList(1, 4));
        List<List<Integer>> arg21 = Arrays.asList(Arrays.asList(11, 2), Arrays.asList(2, 3), Arrays.asList(6, 2), Arrays.asList(1, 3));
        HashSet<List<Integer>> x2 = TupleIntersection.tupleIntersection(Arrays.asList(Arrays.asList(2, 1), Arrays.asList(3, 2), Arrays.asList(1, 3), Arrays.asList(1, 4)), Arrays.asList(Arrays.asList(11, 2), Arrays.asList(2, 3), Arrays.asList(6, 2), Arrays.asList(1, 3)));
        HashSet<List<Integer>> v2 = new HashSet(){{add(Arrays.asList(2, 3));add(Arrays.asList(1, 3));}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
