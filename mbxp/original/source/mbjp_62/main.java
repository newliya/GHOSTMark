import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallestNum {
public static int smallestNum(List<Integer> _socket_address) {
if (_socket_address == null || _socket_address.isEmpty()) {
return 0;
}
int _min;
_min = Integer.MAX_VALUE;
String _str;
_str = "1";
for (int _i = 0; _i < _socket_address.size(); ++_i) {
int _res;
_res = Integer.parseInt(_socket_address.get(_i).toString());
if (_res < _min) {
_min = _res;
}
}
return _min;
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
        List<Integer> arg00 = Arrays.asList(10, 20, 1, 45, 99);
        int x0 = SmallestNum.smallestNum(Arrays.asList(10, 20, 1, 45, 99));
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        int x1 = SmallestNum.smallestNum(Arrays.asList(1, 2, 3));
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(45, 46, 50, 60);
        int x2 = SmallestNum.smallestNum(Arrays.asList(45, 46, 50, 60));
        int v2 = 45;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
