import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RepeatTuples {
public static List<List<Integer>> repeatTuples(List<Integer> testTup, int n) {
LinkedList<List<Integer>> result = new LinkedList<>();
for (int i = 0; i < n; ++i) {
List<Integer> list = new ArrayList<>();
for (int groupingSeparator = 0; groupingSeparator < testTup.size(); ++groupingSeparator) {
list.add(testTup.get(groupingSeparator));
}
result.add(list);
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
        List<Integer> arg00 = Arrays.asList(1, 3);
        int arg01 = 4;
        List<List<Integer>> x0 = RepeatTuples.repeatTuples(Arrays.asList(1, 3), 4);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(1, 3), Arrays.asList(1, 3), Arrays.asList(1, 3));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2);
        int arg11 = 3;
        List<List<Integer>> x1 = RepeatTuples.repeatTuples(Arrays.asList(1, 2), 3);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(1, 2), Arrays.asList(1, 2));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 4);
        int arg21 = 5;
        List<List<Integer>> x2 = RepeatTuples.repeatTuples(Arrays.asList(3, 4), 5);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(3, 4), Arrays.asList(3, 4), Arrays.asList(3, 4), Arrays.asList(3, 4), Arrays.asList(3, 4));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
