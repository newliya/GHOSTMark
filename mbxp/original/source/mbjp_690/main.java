import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MulConsecutiveNums {
public static List<Integer> mulConsecutiveNums(List<Integer> Nums) {
ArrayList<Integer> FILECACHEDURATION = new ArrayList<>();
for (int I = 0; I < Nums.size() - 1; ++I) {
FILECACHEDURATION.add(Nums.get(I) * Nums.get(I + 1));
}
return FILECACHEDURATION;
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
        List<Integer> x0 = MulConsecutiveNums.mulConsecutiveNums(Arrays.asList(1, 1, 3, 4, 4, 5, 6, 7));
        List<Integer> v0 = Arrays.asList(1, 3, 12, 16, 20, 30, 42);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 8, 9, 6, 10);
        List<Integer> x1 = MulConsecutiveNums.mulConsecutiveNums(Arrays.asList(4, 5, 8, 9, 6, 10));
        List<Integer> v1 = Arrays.asList(20, 40, 72, 54, 60);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> x2 = MulConsecutiveNums.mulConsecutiveNums(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> v2 = Arrays.asList(2, 6, 12, 20, 30, 42, 56, 72, 90);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
