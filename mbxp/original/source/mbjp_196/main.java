import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveTuples {
public static List<List<Integer>> removeTuples(List<List<Integer>> _test_list, int _k) {
if (_test_list == null || _test_list.size() == 0) {
return null;
}
ArrayList<List<Integer>> _out_list = new ArrayList<List<Integer>>();
for (List<Integer> _customer_login : _test_list) {
if (_customer_login.size() != _k) {
_out_list.add(_customer_login);
}
}
return _out_list;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(4, 5), Arrays.asList(4), Arrays.asList(8, 6, 7), Arrays.asList(1), Arrays.asList(3, 4, 6, 7));
        int arg01 = 1;
        List<List<Integer>> x0 = RemoveTuples.removeTuples(Arrays.asList(Arrays.asList(4, 5), Arrays.asList(4), Arrays.asList(8, 6, 7), Arrays.asList(1), Arrays.asList(3, 4, 6, 7)), 1);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(4, 5), Arrays.asList(8, 6, 7), Arrays.asList(3, 4, 6, 7));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(4, 5), Arrays.asList(4, 5), Arrays.asList(6, 7), Arrays.asList(1, 2, 3), Arrays.asList(3, 4, 6, 7));
        int arg11 = 2;
        List<List<Integer>> x1 = RemoveTuples.removeTuples(Arrays.asList(Arrays.asList(4, 5), Arrays.asList(4, 5), Arrays.asList(6, 7), Arrays.asList(1, 2, 3), Arrays.asList(3, 4, 6, 7)), 2);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(3, 4, 6, 7));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 4, 4), Arrays.asList(4, 3), Arrays.asList(8, 6, 7), Arrays.asList(1), Arrays.asList(3, 6, 7));
        int arg21 = 3;
        List<List<Integer>> x2 = RemoveTuples.removeTuples(Arrays.asList(Arrays.asList(1, 4, 4), Arrays.asList(4, 3), Arrays.asList(8, 6, 7), Arrays.asList(1), Arrays.asList(3, 6, 7)), 3);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(4, 3), Arrays.asList(1));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
