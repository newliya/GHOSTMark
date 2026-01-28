import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class UniqueProduct {
public static int uniqueProduct(List<Integer> _list_data) {
HashSet<Integer> _set = new HashSet<Integer>();
int _prod;
_prod = 1;
for (Integer _status_msg_parse : _list_data) {
if (!_set.contains(_status_msg_parse)) {
_set.add(_status_msg_parse);
_prod *= _status_msg_parse;
}
}
return _prod;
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
        List<Integer> arg00 = Arrays.asList(10, 20, 30, 40, 20, 50, 60, 40);
        int x0 = UniqueProduct.uniqueProduct(Arrays.asList(10, 20, 30, 40, 20, 50, 60, 40));
        int v0 = 720000000;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 1);
        int x1 = UniqueProduct.uniqueProduct(Arrays.asList(1, 2, 3, 1));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 0, 1, 1);
        int x2 = UniqueProduct.uniqueProduct(Arrays.asList(7, 8, 9, 0, 1, 1));
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
