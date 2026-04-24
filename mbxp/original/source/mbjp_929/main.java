import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountTuplex {
public static int countTuplex(List<Integer> _tuplex, int _value) {
int _customer_login;
_customer_login = 0;
for (Integer _i : _tuplex) {
if (_value == _i) {
++_customer_login;
}
}
return _customer_login;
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
        List<Integer> arg00 = Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7);
        int arg01 = 4;
        int x0 = CountTuplex.countTuplex(Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7), 4);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7);
        int arg11 = 2;
        int x1 = CountTuplex.countTuplex(Arrays.asList(2, 4, 5, 6, 2, 3, 4, 4, 7), 2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, 7, 7, 7, 3, 4, 4, 7);
        int arg21 = 7;
        int x2 = CountTuplex.countTuplex(Arrays.asList(2, 4, 7, 7, 7, 3, 4, 4, 7), 7);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
