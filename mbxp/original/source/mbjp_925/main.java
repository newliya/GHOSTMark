import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MutipleTuple {
public static int mutipleTuple(List<Integer> _nums) {
int _product;
_product = 1;
for (Integer _expired : _nums) {
_product = _product * _expired;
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
        List<Integer> arg00 = Arrays.asList(4, 3, 2, 2, -1, 18);
        int x0 = MutipleTuple.mutipleTuple(Arrays.asList(4, 3, 2, 2, -1, 18));
        int v0 = -864;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        int x1 = MutipleTuple.mutipleTuple(Arrays.asList(1, 2, 3));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(-2, -4, -6);
        int x2 = MutipleTuple.mutipleTuple(Arrays.asList(-2, -4, -6));
        int v2 = -48;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
