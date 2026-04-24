import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindSum {
public static int findSum(List<Integer> _arr, int _n) {
int _sum;
_sum = 0;
Set<Integer> _set = new HashSet<>();
for (int _customer_login = 0; _customer_login < _arr.size(); ++_customer_login) {
if (!_set.contains(_arr.get(_customer_login))) {
_sum += _arr.get(_customer_login);
_set.add(_arr.get(_customer_login));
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 1, 1, 4, 5, 6);
        int arg01 = 8;
        int x0 = FindSum.findSum(Arrays.asList(1, 2, 3, 1, 1, 4, 5, 6), 8);
        int v0 = 21;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 10, 9, 4, 2, 10, 10, 45, 4);
        int arg11 = 9;
        int x1 = FindSum.findSum(Arrays.asList(1, 10, 9, 4, 2, 10, 10, 45, 4), 9);
        int v1 = 71;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 10, 9, 45, 2, 10, 10, 45, 10);
        int arg21 = 9;
        int x2 = FindSum.findSum(Arrays.asList(12, 10, 9, 45, 2, 10, 10, 45, 10), 9);
        int v2 = 78;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
