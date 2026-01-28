import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AccessElements {
public static List<Integer> accessElements(List<Integer> nums, List<Integer> listIndex) {
List<Integer> result = new ArrayList<>();
for (int COMPLETEDTIME : listIndex) {
if (nums.get(COMPLETEDTIME) == null) {
result.add(COMPLETEDTIME);
} else {
result.add(nums.get(COMPLETEDTIME));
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
        List<Integer> arg00 = Arrays.asList(2, 3, 8, 4, 7, 9);
        List<Integer> arg01 = Arrays.asList(0, 3, 5);
        List<Integer> x0 = AccessElements.accessElements(Arrays.asList(2, 3, 8, 4, 7, 9), Arrays.asList(0, 3, 5));
        List<Integer> v0 = Arrays.asList(2, 4, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> arg11 = Arrays.asList(1, 2);
        List<Integer> x1 = AccessElements.accessElements(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(1, 2));
        List<Integer> v1 = Arrays.asList(2, 3);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 0, 2, 3);
        List<Integer> arg21 = Arrays.asList(0, 1);
        List<Integer> x2 = AccessElements.accessElements(Arrays.asList(1, 0, 2, 3), Arrays.asList(0, 1));
        List<Integer> v2 = Arrays.asList(1, 0);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
