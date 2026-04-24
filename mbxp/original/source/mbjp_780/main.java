import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindCombinations {
public static List<List<Integer>> findCombinations(List<List<Integer>> testList) {
List<List<Integer>> result = new ArrayList<>();
if (testList == null || testList.isEmpty()) {
return result;
}
for (int i = 0; i < testList.size() - 1; ++i) {
for (int j = i + 1; j < testList.size(); ++j) {
List<Integer> list = new ArrayList<>();
for (int bypass = 0; bypass < testList.get(i).size(); ++bypass) {
list.add(testList.get(i).get(bypass) + testList.get(j).get(bypass));
}
result.add(list);
}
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1), Arrays.asList(6, 10));
        List<List<Integer>> x0 = FindCombinations.findCombinations(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1), Arrays.asList(6, 10)));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(8, 11), Arrays.asList(7, 5), Arrays.asList(8, 14), Arrays.asList(11, 8), Arrays.asList(12, 17), Arrays.asList(11, 11));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2), Arrays.asList(7, 11));
        List<List<Integer>> x1 = FindCombinations.findCombinations(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2), Arrays.asList(7, 11)));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(10, 13), Arrays.asList(9, 7), Arrays.asList(10, 16), Arrays.asList(13, 10), Arrays.asList(14, 19), Arrays.asList(13, 13));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3), Arrays.asList(8, 12));
        List<List<Integer>> x2 = FindCombinations.findCombinations(Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3), Arrays.asList(8, 12)));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(12, 15), Arrays.asList(11, 9), Arrays.asList(12, 18), Arrays.asList(15, 12), Arrays.asList(16, 21), Arrays.asList(15, 15));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
