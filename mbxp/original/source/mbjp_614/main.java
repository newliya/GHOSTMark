import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CummulativeSum {
public static int cummulativeSum(List<List<Integer>> _test_list) {
int _sum;
_sum = 0;
int _n;
_n = _test_list.size();
for (int _hdfs_output_switcher = 0; _hdfs_output_switcher < _n; ++_hdfs_output_switcher) {
List<Integer> _list;
_list = _test_list.get(_hdfs_output_switcher);
for (int _j = 0; _j < _list.size(); ++_j) {
_sum += _list.get(_j);
}
}
return _sum;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 6, 7), Arrays.asList(2, 6));
        int x0 = CummulativeSum.cummulativeSum(Arrays.asList(Arrays.asList(1, 3), Arrays.asList(5, 6, 7), Arrays.asList(2, 6)));
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7, 8), Arrays.asList(3, 7));
        int x1 = CummulativeSum.cummulativeSum(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7, 8), Arrays.asList(3, 7)));
        int v1 = 37;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8, 9), Arrays.asList(4, 8));
        int x2 = CummulativeSum.cummulativeSum(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8, 9), Arrays.asList(4, 8)));
        int v2 = 44;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
