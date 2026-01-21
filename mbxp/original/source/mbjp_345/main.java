import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DiffConsecutivenums {
public static List<Integer> diffConsecutivenums(List<Integer> nums) {
List<Integer> result = new ArrayList<>();
for (int BIGTABLE = 1; BIGTABLE < nums.size(); ++BIGTABLE) {
int diff;
diff = nums.get(BIGTABLE) - nums.get(BIGTABLE - 1);
result.add(diff);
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
        List<Integer> arg00 = Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7);
        List<Integer> x0 = DiffConsecutivenums.diffConsecutivenums(Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7));
        List<Integer> v0 = Arrays.asList(0, 2, 1, 0, 1, 1, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 8, 9, 6, 10);
        List<Integer> x1 = DiffConsecutivenums.diffConsecutivenums(Arrays.asList(4, 5, 8, 9, 6, 10));
        List<Integer> v1 = Arrays.asList(1, 3, 1, -3, 4);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2, 3, 4, 4, 4, 4, 5, 7);
        List<Integer> x2 = DiffConsecutivenums.diffConsecutivenums(Arrays.asList(0, 1, 2, 3, 4, 4, 4, 4, 5, 7));
        List<Integer> v2 = Arrays.asList(1, 1, 1, 1, 0, 0, 0, 1, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
