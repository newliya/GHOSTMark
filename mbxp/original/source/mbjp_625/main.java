import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SwapList {
public static List<Integer> swapList(List<Integer> _customer_login) {
List<Integer> _ret = new ArrayList<>();
for (int _i = 0; _i < _customer_login.size(); ++_i) {
_ret.add(_customer_login.get(_i));
}
Collections.swap(_ret, 0, _customer_login.size() - 1);
return _ret;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        List<Integer> x0 = SwapList.swapList(Arrays.asList(1, 2, 3));
        List<Integer> v0 = Arrays.asList(3, 2, 1);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 4);
        List<Integer> x1 = SwapList.swapList(Arrays.asList(1, 2, 3, 4, 4));
        List<Integer> v1 = Arrays.asList(4, 2, 3, 4, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, 6);
        List<Integer> x2 = SwapList.swapList(Arrays.asList(4, 5, 6));
        List<Integer> v2 = Arrays.asList(6, 5, 4);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
