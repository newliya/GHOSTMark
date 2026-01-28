import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MergeSort {
public static List<Integer> mergeSort(List<Integer> x) {
if (x.size() == 1) {
return x;
}
List<Integer> x2 = new ArrayList<>();
int sQLRecoverableUnitImpl;
sQLRecoverableUnitImpl = 0;
for (; sQLRecoverableUnitImpl < x.size();) {
x2.add(x.get(sQLRecoverableUnitImpl));
++sQLRecoverableUnitImpl;
}
Collections.sort(x2);
return x2;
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
        List<Integer> arg00 = Arrays.asList(3, 4, 2, 6, 5, 7, 1, 9);
        List<Integer> x0 = MergeSort.mergeSort(Arrays.asList(3, 4, 2, 6, 5, 7, 1, 9));
        List<Integer> v0 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 25, 45, 78, 11, 33, 19);
        List<Integer> x1 = MergeSort.mergeSort(Arrays.asList(7, 25, 45, 78, 11, 33, 19));
        List<Integer> v1 = Arrays.asList(7, 11, 19, 25, 33, 45, 78);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 1, 4, 9, 8);
        List<Integer> x2 = MergeSort.mergeSort(Arrays.asList(3, 1, 4, 9, 8));
        List<Integer> v2 = Arrays.asList(1, 3, 4, 8, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
