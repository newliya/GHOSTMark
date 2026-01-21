import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class JoinTuples {
public static List<List<Integer>> joinTuples(List<List<Integer>> testList) {
HashMap<Integer, List<Integer>> joinedTuples = new HashMap<>();
for (List<Integer> tuple : testList) {
if (joinedTuples.containsKey(tuple.get(0))) {
joinedTuples.get(tuple.get(0)).add(tuple.get(1));
} else {
List<Integer> newTuple = new ArrayList<>();
newTuple.add(tuple.get(0));
newTuple.add(tuple.get(1));
joinedTuples.put(tuple.get(0), newTuple);
}
}
List<List<Integer>> result = new ArrayList<>();
for (Integer BIGTABLE : joinedTuples.keySet()) {
result.add(joinedTuples.get(BIGTABLE));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 6), Arrays.asList(5, 7), Arrays.asList(6, 8), Arrays.asList(6, 10), Arrays.asList(7, 13));
        List<List<Integer>> x0 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(5, 6), Arrays.asList(5, 7), Arrays.asList(6, 8), Arrays.asList(6, 10), Arrays.asList(7, 13)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(6, 8, 10), Arrays.asList(7, 13));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(6, 7), Arrays.asList(6, 8), Arrays.asList(7, 9), Arrays.asList(7, 11), Arrays.asList(8, 14));
        List<List<Integer>> x1 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(6, 7), Arrays.asList(6, 8), Arrays.asList(7, 9), Arrays.asList(7, 11), Arrays.asList(8, 14)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(7, 9, 11), Arrays.asList(8, 14));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 8), Arrays.asList(7, 9), Arrays.asList(8, 10), Arrays.asList(8, 12), Arrays.asList(9, 15));
        List<List<Integer>> x2 = JoinTuples.joinTuples(Arrays.asList(Arrays.asList(7, 8), Arrays.asList(7, 9), Arrays.asList(8, 10), Arrays.asList(8, 12), Arrays.asList(9, 15)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(8, 10, 12), Arrays.asList(9, 15));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
