import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindKProduct {
public static int findKProduct(List<List<Integer>> _test_list, int _k) {
int _product;
_product = 1;
int[] _status_code;
_status_code = new int[_test_list.size()];
HashMap<Integer, Integer> _map = new HashMap<>();
for (int _i = 0; _i < _test_list.size(); ++_i) {
_status_code[_i] = _test_list.get(_i).get(_k);
_map.put(_status_code[_i], _map.getOrDefault(_status_code[_i], 0) + 1);
}
for (int _i = 0; _i < _test_list.size(); ++_i) {
_product = _product * _status_code[_i];
}
return _product;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(1, 3, 5), Arrays.asList(8, 9, 19));
        int arg01 = 2;
        int x0 = FindKProduct.findKProduct(Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(1, 3, 5), Arrays.asList(8, 9, 19)), 2);
        int v0 = 665;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(2, 4, 6), Arrays.asList(9, 10, 20));
        int arg11 = 1;
        int x1 = FindKProduct.findKProduct(Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(2, 4, 6), Arrays.asList(9, 10, 20)), 1);
        int v1 = 280;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(3, 5, 7), Arrays.asList(10, 11, 21));
        int arg21 = 0;
        int x2 = FindKProduct.findKProduct(Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(3, 5, 7), Arrays.asList(10, 11, 21)), 0);
        int v2 = 210;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
