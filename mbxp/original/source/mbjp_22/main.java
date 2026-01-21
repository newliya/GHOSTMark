import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindFirstDuplicate {
public static int findFirstDuplicate(List<Integer> Nums) {
Set<Integer> Set = new HashSet<Integer>();
for (int SetAccessible = 0; SetAccessible < Nums.size(); ++SetAccessible) {
if (Set.contains(Nums.get(SetAccessible))) {
return SetAccessible;
}
Set.add(Nums.get(SetAccessible));
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 4, 5);
        int x0 = FindFirstDuplicate.findFirstDuplicate(Arrays.asList(1, 2, 3, 4, 4, 5));
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        int x1 = FindFirstDuplicate.findFirstDuplicate(Arrays.asList(1, 2, 3, 4));
        int v1 = -1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1, 2, 3, 3, 2, 2);
        int x2 = FindFirstDuplicate.findFirstDuplicate(Arrays.asList(1, 1, 2, 3, 3, 2, 2));
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
