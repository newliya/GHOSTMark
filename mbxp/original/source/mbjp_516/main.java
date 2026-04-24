import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RadixSort {
public static List<Integer> radixSort(List<Integer> _customer_login) {
int _max;
_max = -1;
for (int _i : _customer_login) {
_max = Math.max(_max, _i);
}
List<List<Integer>> _buckets = new ArrayList<List<Integer>>();
for (int _i = 0; _i < 10; ++_i) {
_buckets.add(new ArrayList<Integer>());
}
for (int _i : _customer_login) {
int _digit;
_digit = (_max + "").length() - 1;
_buckets.get(_digit).add(_i);
}
for (int _i = 0; _i < _buckets.size(); ++_i) {
Collections.sort(_buckets.get(_i));
}
List<Integer> _sorted_nums = new ArrayList<Integer>();
for (List<Integer> _bucket : _buckets) {
_sorted_nums.addAll(_bucket);
}
return _sorted_nums;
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
        List<Integer> arg00 = Arrays.asList(15, 79, 25, 68, 37);
        List<Integer> x0 = RadixSort.radixSort(Arrays.asList(15, 79, 25, 68, 37));
        List<Integer> v0 = Arrays.asList(15, 25, 37, 68, 79);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(9, 11, 8, 7, 3, 2);
        List<Integer> x1 = RadixSort.radixSort(Arrays.asList(9, 11, 8, 7, 3, 2));
        List<Integer> v1 = Arrays.asList(2, 3, 7, 8, 9, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(36, 12, 24, 26, 29);
        List<Integer> x2 = RadixSort.radixSort(Arrays.asList(36, 12, 24, 26, 29));
        List<Integer> v2 = Arrays.asList(12, 24, 26, 29, 36);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
