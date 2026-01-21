import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SpecifiedElement {
public static List<Integer> specifiedElement(List<List<Integer>> Nums, int N) {
if (Nums == null || Nums.size() == 0) {
return Collections.emptyList();
}
List<Integer> SetAccessible = new ArrayList<Integer>();
for (int I = 0; I < Nums.size(); ++I) {
SetAccessible.add(Nums.get(I).get(N));
}
return SetAccessible;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5));
        int arg01 = 0;
        List<Integer> x0 = SpecifiedElement.specifiedElement(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5)), 0);
        List<Integer> v0 = Arrays.asList(1, 4, 7);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5));
        int arg11 = 2;
        List<Integer> x1 = SpecifiedElement.specifiedElement(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5)), 2);
        List<Integer> v1 = Arrays.asList(3, 6, 9);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5));
        int arg21 = 3;
        List<Integer> x2 = SpecifiedElement.specifiedElement(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 1, 9, 5)), 3);
        List<Integer> v2 = Arrays.asList(2, 2, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
