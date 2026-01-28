import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HeapSort {
public static List<Integer> heapSort(List<Integer> iterable) {
List<Integer> sorted = new ArrayList<>();
for (int i = 0; i < iterable.size(); ++i) {
sorted.add(iterable.get(i));
}
Collections.sort(sorted);
List<Integer> sTATUSMSGPARSE = new ArrayList<>();
for (int i = 0; i < sorted.size(); ++i) {
sTATUSMSGPARSE.add(sorted.get(i));
}
return sTATUSMSGPARSE;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5, 7, 9, 2, 4, 6, 8, 0);
        List<Integer> x0 = HeapSort.heapSort(Arrays.asList(1, 3, 5, 7, 9, 2, 4, 6, 8, 0));
        List<Integer> v0 = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        List<Integer> x1 = HeapSort.heapSort(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58));
        List<Integer> v1 = Arrays.asList(14, 22, 25, 25, 35, 58, 65, 75, 85);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 1, 9, 5);
        List<Integer> x2 = HeapSort.heapSort(Arrays.asList(7, 1, 9, 5));
        List<Integer> v2 = Arrays.asList(1, 5, 7, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
