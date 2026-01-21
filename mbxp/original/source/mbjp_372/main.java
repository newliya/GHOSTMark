import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HeapAssending {
public static List<Integer> heapAssending(List<Integer> Nums) {
List<Integer> Cluminance = new ArrayList<>();
for (int I = 0; I < Nums.size(); ++I) {
Cluminance.add(Nums.get(I));
}
Collections.sort(Cluminance);
return Cluminance;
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
        List<Integer> arg00 = Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1);
        List<Integer> x0 = HeapAssending.heapAssending(Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1));
        List<Integer> v0 = Arrays.asList(1, 2, 3, 4, 7, 8, 9, 9, 10, 14, 18);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        List<Integer> x1 = HeapAssending.heapAssending(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58));
        List<Integer> v1 = Arrays.asList(14, 22, 25, 25, 35, 58, 65, 75, 85);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 3, 5, 7, 9, 2, 4, 6, 8, 0);
        List<Integer> x2 = HeapAssending.heapAssending(Arrays.asList(1, 3, 5, 7, 9, 2, 4, 6, 8, 0));
        List<Integer> v2 = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
