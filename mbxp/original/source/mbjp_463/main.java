import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxSubarrayProduct {
public static int maxSubarrayProduct(List<Integer> arr) {
int statusCode;
statusCode = Integer.MIN_VALUE;
for (int i = 0; i < arr.size(); ++i) {
for (int j = i + 1; j < arr.size(); ++j) {
int product;
product = 1;
for (int k = i; k <= j; ++k) {
product = product * arr.get(k);
}
statusCode = Math.max(product, statusCode);
}
}
return statusCode;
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
        List<Integer> arg00 = Arrays.asList(1, -2, -3, 0, 7, -8, -2);
        int x0 = MaxSubarrayProduct.maxSubarrayProduct(Arrays.asList(1, -2, -3, 0, 7, -8, -2));
        int v0 = 112;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(6, -3, -10, 0, 2);
        int x1 = MaxSubarrayProduct.maxSubarrayProduct(Arrays.asList(6, -3, -10, 0, 2));
        int v1 = 180;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-2, -40, 0, -2, -3);
        int x2 = MaxSubarrayProduct.maxSubarrayProduct(Arrays.asList(-2, -40, 0, -2, -3));
        int v2 = 80;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
