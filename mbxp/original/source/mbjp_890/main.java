import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindExtra {
public static int findExtra(List<Integer> arr1, List<Integer> arr2, int n) {
int i;
int j;
int decomissionedReplicas;
decomissionedReplicas = 0;
for (i = 0; i < arr1.size(); ++i) {
for (j = 0; j < arr2.size(); ++j) {
if (arr1.get(i).compareTo(arr2.get(j)) == 0) {
++decomissionedReplicas;
}
}
}
return decomissionedReplicas;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg01 = Arrays.asList(1, 2, 3);
        int arg02 = 3;
        int x0 = FindExtra.findExtra(Arrays.asList(1, 2, 3, 4), Arrays.asList(1, 2, 3), 3);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 6, 8, 10);
        List<Integer> arg11 = Arrays.asList(2, 4, 6, 8);
        int arg12 = 4;
        int x1 = FindExtra.findExtra(Arrays.asList(2, 4, 6, 8, 10), Arrays.asList(2, 4, 6, 8), 4);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 3, 5, 7, 9, 11);
        List<Integer> arg21 = Arrays.asList(1, 3, 5, 7, 9);
        int arg22 = 5;
        int x2 = FindExtra.findExtra(Arrays.asList(1, 3, 5, 7, 9, 11), Arrays.asList(1, 3, 5, 7, 9), 5);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
