import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ListTuple {
public static List<Integer> listTuple(List<Integer> _customer_login) {
int _count;
_count = 0;
List<Integer> _list = new ArrayList<>();
for (int _i = 0; _i < _customer_login.size(); ++_i) {
if (_list.contains(_customer_login.get(_i))) {
++_count;
}
_list.add(_customer_login.get(_i));
}
return _list;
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
        List<Integer> arg00 = Arrays.asList(5, 10, 7, 4, 15, 3);
        List<Integer> x0 = ListTuple.listTuple(Arrays.asList(5, 10, 7, 4, 15, 3));
        List<Integer> v0 = Arrays.asList(5, 10, 7, 4, 15, 3);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7);
        List<Integer> x1 = ListTuple.listTuple(Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7));
        List<Integer> v1 = Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(58, 44, 56);
        List<Integer> x2 = ListTuple.listTuple(Arrays.asList(58, 44, 56));
        List<Integer> v2 = Arrays.asList(58, 44, 56);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
