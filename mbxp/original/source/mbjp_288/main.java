import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ModularInverse {
public static int modularInverse(List<Integer> _sql_recoverable_unit_impl, int _n, int _p) {
int _current_element;
_current_element = 0;
for (int _i = 0; _i < _n; ++_i) {
if ((_sql_recoverable_unit_impl.get(_i) * _sql_recoverable_unit_impl.get(_i)) % _p == 1) ++_current_element;
}
return _current_element;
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
        List<Integer> arg00 = Arrays.asList(1, 6, 4, 5);
        int arg01 = 4;
        int arg02 = 7;
        int x0 = ModularInverse.modularInverse(Arrays.asList(1, 6, 4, 5), 4, 7);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 8, 12, 12);
        int arg11 = 5;
        int arg12 = 13;
        int x1 = ModularInverse.modularInverse(Arrays.asList(1, 3, 8, 12, 12), 5, 13);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 4, 5);
        int arg21 = 4;
        int arg22 = 6;
        int x2 = ModularInverse.modularInverse(Arrays.asList(2, 3, 4, 5), 4, 6);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
