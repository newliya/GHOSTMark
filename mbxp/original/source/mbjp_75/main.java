import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindTuples {
public static String findTuples(List<List<Integer>> TestList, int K) {
List<List<Integer>> Descriptors = new ArrayList<>();
for (List<Integer> Test : TestList) {
if (Test.get(0) % K == 0 && Test.get(1) % K == 0 && Test.get(2) % K == 0) {
Descriptors.add(Test);
}
}
if (Descriptors.size() == 0) {
return "[]";
} else {
return String.format("[(%s, %s, %s)]", Descriptors.get(0).get(0), Descriptors.get(0).get(1), Descriptors.get(0).get(2));
}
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(6, 24, 12), Arrays.asList(7, 9, 6), Arrays.asList(12, 18, 21));
        int arg01 = 6;
        String x0 = FindTuples.findTuples(Arrays.asList(Arrays.asList(6, 24, 12), Arrays.asList(7, 9, 6), Arrays.asList(12, 18, 21)), 6);
        String v0 = "[(6, 24, 12)]";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(5, 25, 30), Arrays.asList(4, 2, 3), Arrays.asList(7, 8, 9));
        int arg11 = 5;
        String x1 = FindTuples.findTuples(Arrays.asList(Arrays.asList(5, 25, 30), Arrays.asList(4, 2, 3), Arrays.asList(7, 8, 9)), 5);
        String v1 = "[(5, 25, 30)]";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 9, 16), Arrays.asList(8, 16, 4), Arrays.asList(19, 17, 18));
        int arg21 = 4;
        String x2 = FindTuples.findTuples(Arrays.asList(Arrays.asList(7, 9, 16), Arrays.asList(8, 16, 4), Arrays.asList(19, 17, 18)), 4);
        String v2 = "[(8, 16, 4)]";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
