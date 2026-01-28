import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Frequency {
public static int frequency(List<Integer> _a, int _x) {
int _count;
_count = 0;
int _socket_address;
_socket_address = 0;
for (int _i = 0; _i < _a.size(); ++_i) {
if (_a.get(_i) == _x) {
++_count;
++_socket_address;
}
}
return _socket_address;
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
        int arg01 = 4;
        int x0 = Frequency.frequency(Arrays.asList(1, 2, 3), 4);
        int v0 = 0;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        int arg11 = 3;
        int x1 = Frequency.frequency(Arrays.asList(1, 2, 2, 3, 3, 3, 4), 3);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2, 3, 1, 2);
        int arg21 = 1;
        int x2 = Frequency.frequency(Arrays.asList(0, 1, 2, 3, 1, 2), 1);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
