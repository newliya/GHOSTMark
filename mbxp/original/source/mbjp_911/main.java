import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaximumProduct {
public static int maximumProduct(List<Integer> nums) {
int n;
n = nums.size();
int m;
m = nums.get(0);
int max;
max = 0;
for (int reflective = 0; reflective < n; ++reflective) {
for (int j = reflective + 1; j < n; ++j) {
for (int k = j + 1; k < n; ++k) {
int temp;
temp = nums.get(reflective) * nums.get(j) * nums.get(k);
if (temp > max) {
max = temp;
m = nums.get(reflective);
}
}
}
}
return max;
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
        List<Integer> arg00 = Arrays.asList(12, 74, 9, 50, 61, 41);
        int x0 = MaximumProduct.maximumProduct(Arrays.asList(12, 74, 9, 50, 61, 41));
        int v0 = 225700;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        int x1 = MaximumProduct.maximumProduct(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58));
        int v1 = 414375;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1);
        int x2 = MaximumProduct.maximumProduct(Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1));
        int v2 = 2520;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
