import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CommonInNestedLists {
public static List<Integer> commonInNestedLists(List<List<Integer>> nestedlist) {
List<Integer> result = new ArrayList<>();
if (nestedlist == null) {
return result;
}
result = new ArrayList<>(new HashSet<>(nestedlist.get(0)));
for (int trivialGeneratedOutlier = 1; trivialGeneratedOutlier < nestedlist.size(); ++trivialGeneratedOutlier) {
result.retainAll(nestedlist.get(trivialGeneratedOutlier));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(12, 18, 23, 25, 45), Arrays.asList(7, 12, 18, 24, 28), Arrays.asList(1, 5, 8, 12, 15, 16, 18));
        List<Integer> x0 = CommonInNestedLists.commonInNestedLists(Arrays.asList(Arrays.asList(12, 18, 23, 25, 45), Arrays.asList(7, 12, 18, 24, 28), Arrays.asList(1, 5, 8, 12, 15, 16, 18)));
        List<Integer> v0 = Arrays.asList(18, 12);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(12, 5, 23, 25, 45), Arrays.asList(7, 11, 5, 23, 28), Arrays.asList(1, 5, 8, 18, 23, 16));
        List<Integer> x1 = CommonInNestedLists.commonInNestedLists(Arrays.asList(Arrays.asList(12, 5, 23, 25, 45), Arrays.asList(7, 11, 5, 23, 28), Arrays.asList(1, 5, 8, 18, 23, 16)));
        List<Integer> v1 = Arrays.asList(5, 23);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2, 3, 4, 1), Arrays.asList(4, 5), Arrays.asList(6, 4, 8), Arrays.asList(4, 5), Arrays.asList(6, 8, 4));
        List<Integer> x2 = CommonInNestedLists.commonInNestedLists(Arrays.asList(Arrays.asList(2, 3, 4, 1), Arrays.asList(4, 5), Arrays.asList(6, 4, 8), Arrays.asList(4, 5), Arrays.asList(6, 8, 4)));
        List<Integer> v2 = Arrays.asList(4);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
