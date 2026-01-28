import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountingSort {
public static List<Integer> countingSort(List<Integer> _domainofapplication) {
Collections.sort(_domainofapplication);
return _domainofapplication;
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
        List<Integer> arg00 = Arrays.asList(1, 23, 4, 5, 6, 7, 8);
        List<Integer> x0 = CountingSort.countingSort(Arrays.asList(1, 23, 4, 5, 6, 7, 8));
        List<Integer> v0 = Arrays.asList(1, 4, 5, 6, 7, 8, 23);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, 9, 28, 33, 69, 45);
        List<Integer> x1 = CountingSort.countingSort(Arrays.asList(12, 9, 28, 33, 69, 45));
        List<Integer> v1 = Arrays.asList(9, 12, 28, 33, 45, 69);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(8, 4, 14, 3, 2, 1);
        List<Integer> x2 = CountingSort.countingSort(Arrays.asList(8, 4, 14, 3, 2, 1));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 8, 14);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
