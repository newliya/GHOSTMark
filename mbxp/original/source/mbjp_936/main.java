import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReArrangeTuples {
public static List<List<Integer>> reArrangeTuples(List<List<Integer>> testList, List<Integer> ordList) {
List<List<Integer>> list = new ArrayList<>();
for (int i = 0; i < ordList.size(); ++i) {
for (int customerLogin = 0; customerLogin < testList.size(); ++customerLogin) {
if (ordList.get(i) == testList.get(customerLogin).get(0)) {
list.add(testList.get(customerLogin));
}
}
}
return list;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(4, 3), Arrays.asList(1, 9), Arrays.asList(2, 10), Arrays.asList(3, 2));
        List<Integer> arg01 = Arrays.asList(1, 4, 2, 3);
        List<List<Integer>> x0 = ReArrangeTuples.reArrangeTuples(Arrays.asList(Arrays.asList(4, 3), Arrays.asList(1, 9), Arrays.asList(2, 10), Arrays.asList(3, 2)), Arrays.asList(1, 4, 2, 3));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(1, 9), Arrays.asList(4, 3), Arrays.asList(2, 10), Arrays.asList(3, 2));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(5, 4), Arrays.asList(2, 10), Arrays.asList(3, 11), Arrays.asList(4, 3));
        List<Integer> arg11 = Arrays.asList(3, 4, 2, 3);
        List<List<Integer>> x1 = ReArrangeTuples.reArrangeTuples(Arrays.asList(Arrays.asList(5, 4), Arrays.asList(2, 10), Arrays.asList(3, 11), Arrays.asList(4, 3)), Arrays.asList(3, 4, 2, 3));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(3, 11), Arrays.asList(4, 3), Arrays.asList(2, 10), Arrays.asList(3, 11));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(6, 3), Arrays.asList(3, 8), Arrays.asList(5, 7), Arrays.asList(2, 4));
        List<Integer> arg21 = Arrays.asList(2, 5, 3, 6);
        List<List<Integer>> x2 = ReArrangeTuples.reArrangeTuples(Arrays.asList(Arrays.asList(6, 3), Arrays.asList(3, 8), Arrays.asList(5, 7), Arrays.asList(2, 4)), Arrays.asList(2, 5, 3, 6));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(5, 7), Arrays.asList(3, 8), Arrays.asList(6, 3));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
