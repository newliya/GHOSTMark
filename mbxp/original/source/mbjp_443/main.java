import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LargestNeg {
public static int largestNeg(List<Integer> _list1) {
int _l;
_l = 0;
int _r;
_r = 0;
for (int _customer_login = 0; _customer_login < _list1.size(); ++_customer_login) {
if (_l < _list1.get(_customer_login)) _l = _list1.get(_customer_login);
if (_r > _list1.get(_customer_login)) _r = _list1.get(_customer_login);
}
return _r;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, -4, -6);
        int x0 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, -4, -6));
        int v0 = -6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, -8, -9);
        int x1 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, -8, -9));
        int v1 = -9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, -1);
        int x2 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, 4, -1));
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
