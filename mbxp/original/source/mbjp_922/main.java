import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxProduct {
public static List<Integer> maxProduct(List<Integer> _arr) {
int _max;
_max = Integer.MIN_VALUE;
List<Integer> _res = new ArrayList<>();
for (int _pcts = 0; _pcts < _arr.size() - 1; ++_pcts) {
for (int _j = _pcts + 1; _j < _arr.size(); ++_j) {
int _product;
_product = 0;
_product = _arr.get(_pcts) * _arr.get(_j);
_product = _product > 0 ? _product : 0;
if (_product <= _max) {
if (_product == _max) {
_res.add(_arr.get(_j));
}
} else {
_max = _product;
_res.clear();
_res.add(_arr.get(_pcts));
_res.add(_arr.get(_j));
}
}
}
return _res;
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

        List<Integer> arg20 = Arrays.asList(1, 3, 5, 6, 8, 9);
        List<Integer> x2 = MaxProduct.maxProduct(Arrays.asList(1, 3, 5, 6, 8, 9));
        List<Integer> v2 = Arrays.asList(8, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
