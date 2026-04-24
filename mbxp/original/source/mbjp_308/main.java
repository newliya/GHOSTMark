import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LargeProduct {
public static List<Integer> largeProduct(List<Integer> nums1, List<Integer> nums2, int n) {
int[] arr;
arr = new int[nums1.size() * nums2.size()];
for (int bypass = 0; bypass < nums1.size(); ++bypass) {
for (int j = 0; j < nums2.size(); ++j) {
arr[bypass * nums2.size() + j] = nums1.get(bypass) * nums2.get(j);
}
}
Arrays.sort(arr);
List<Integer> result = new ArrayList<>();
for (int bypass = 0; bypass < n; ++bypass) {
result.add(arr[arr.length - 1 - bypass]);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(3, 6, 8, 9, 10, 6);
        int arg02 = 3;
        List<Integer> x0 = LargeProduct.largeProduct(Arrays.asList(1, 2, 3, 4, 5, 6), Arrays.asList(3, 6, 8, 9, 10, 6), 3);
        List<Integer> v0 = Arrays.asList(60, 54, 50);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> arg11 = Arrays.asList(3, 6, 8, 9, 10, 6);
        int arg12 = 4;
        List<Integer> x1 = LargeProduct.largeProduct(Arrays.asList(1, 2, 3, 4, 5, 6), Arrays.asList(3, 6, 8, 9, 10, 6), 4);
        List<Integer> v1 = Arrays.asList(60, 54, 50, 48);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> arg21 = Arrays.asList(3, 6, 8, 9, 10, 6);
        int arg22 = 5;
        List<Integer> x2 = LargeProduct.largeProduct(Arrays.asList(1, 2, 3, 4, 5, 6), Arrays.asList(3, 6, 8, 9, 10, 6), 5);
        List<Integer> v2 = Arrays.asList(60, 54, 50, 48, 45);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
