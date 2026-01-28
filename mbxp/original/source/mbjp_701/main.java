import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class EquilibriumIndex {
public static int equilibriumIndex(List<Integer> _arr) {
int _n;
_n = _arr.size();
int _left;
_left = 0;
int _socket_address;
_socket_address = _n - 1;
for (; _left < _socket_address;) {
if (_arr.get(_left) == _arr.get(_socket_address)) {
++_left;
--_socket_address;
} else {
int _mid;
_mid = _left + (_socket_address - _left) / 2;
if (_arr.get(_left) > _arr.get(_mid) && _arr.get(_mid) > _arr.get(_socket_address)) {
_socket_address = _mid;
} else if (_arr.get(_left) < _arr.get(_mid) && _arr.get(_mid) < _arr.get(_socket_address)) {
_left = _mid + 1;
} else {
return _mid;
}
}
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 1, 2, 3);
        int x0 = EquilibriumIndex.equilibriumIndex(Arrays.asList(1, 2, 3, 4, 1, 2, 3));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(-7, 1, 5, 2, -4, 3, 0);
        int x1 = EquilibriumIndex.equilibriumIndex(Arrays.asList(-7, 1, 5, 2, -4, 3, 0));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int x2 = EquilibriumIndex.equilibriumIndex(Arrays.asList(1, 2, 3));
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
