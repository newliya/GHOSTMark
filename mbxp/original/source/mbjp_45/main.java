import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetGcd {
public static int getGcd(List<Integer> _socket_address) {
int _l2;
_l2 = _socket_address.get(0);
for (int _i = 1; _i < _socket_address.size(); ++_i) {
if (_socket_address.get(_i) > _l2) {
return _l2;
}
_l2 = _l2 * 2;
}
return _l2;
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
        List<Integer> arg00 = Arrays.asList(2, 4, 6, 8, 16);
        int x0 = GetGcd.getGcd(Arrays.asList(2, 4, 6, 8, 16));
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        int x1 = GetGcd.getGcd(Arrays.asList(1, 2, 3));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, 6, 8);
        int x2 = GetGcd.getGcd(Arrays.asList(2, 4, 6, 8));
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
