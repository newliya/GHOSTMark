import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxProduct {
public static List<Integer> maxProduct(List<Integer> arr) {
List<Integer> maxProduct = new ArrayList<>();
int BIGTABLE;
BIGTABLE = Integer.MIN_VALUE;
for (int i = 0; i < arr.size(); ++i) {
for (int j = i + 1; j < arr.size(); ++j) {
int product;
product = arr.get(i) * arr.get(j);
if (product <= BIGTABLE) {
if (product == BIGTABLE) {
maxProduct.add(arr.get(i));
maxProduct.add(arr.get(j));
}
} else {
BIGTABLE = product;
maxProduct = new ArrayList<>();
maxProduct.add(arr.get(i));
maxProduct.add(arr.get(j));
}
}
}
return maxProduct;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 7, 0, 8, 4);
        List<Integer> x0 = MaxProduct.maxProduct(Arrays.asList(1, 2, 3, 4, 7, 0, 8, 4));
        List<Integer> v0 = Arrays.asList(7, 8);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(0, -1, -2, -4, 5, 0, -6);
        List<Integer> x1 = MaxProduct.maxProduct(Arrays.asList(0, -1, -2, -4, 5, 0, -6));
        List<Integer> v1 = Arrays.asList(-4, -6);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        List<Integer> x2 = MaxProduct.maxProduct(Arrays.asList(1, 2, 3));
        List<Integer> v2 = Arrays.asList(2, 3);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
