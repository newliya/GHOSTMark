import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindKth {
public static int findKth(List<Integer> arr1, List<Integer> arr2, int m, int partition, int k) {
int i;
i = 0;
int j;
j = 0;
List<Integer> arr = new ArrayList<>();
for (; i < arr1.size() && j < arr2.size();) {
if (arr1.get(i) <= arr2.get(j)) {
arr.add(arr1.get(i));
++i;
} else {
arr.add(arr2.get(j));
++j;
}
}
if (i < arr1.size()) {
return arr.get(k - 1);
} else {
return arr.get(k - 1);
}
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
        List<Integer> arg00 = Arrays.asList(2, 3, 6, 7, 9);
        List<Integer> arg01 = Arrays.asList(1, 4, 8, 10);
        int arg02 = 5;
        int arg03 = 4;
        int arg04 = 5;
        int x0 = FindKth.findKth(Arrays.asList(2, 3, 6, 7, 9), Arrays.asList(1, 4, 8, 10), 5, 4, 5);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(100, 112, 256, 349, 770);
        List<Integer> arg11 = Arrays.asList(72, 86, 113, 119, 265, 445, 892);
        int arg12 = 5;
        int arg13 = 7;
        int arg14 = 7;
        int x1 = FindKth.findKth(Arrays.asList(100, 112, 256, 349, 770), Arrays.asList(72, 86, 113, 119, 265, 445, 892), 5, 7, 7);
        int v1 = 256;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(3, 4, 7, 8, 10);
        List<Integer> arg21 = Arrays.asList(2, 5, 9, 11);
        int arg22 = 5;
        int arg23 = 4;
        int arg24 = 6;
        int x2 = FindKth.findKth(Arrays.asList(3, 4, 7, 8, 10), Arrays.asList(2, 5, 9, 11), 5, 4, 6);
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
