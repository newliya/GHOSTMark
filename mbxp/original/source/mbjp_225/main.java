import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMin {
public static int findMin(List<Integer> _socket_address, int _low, int _high) {
if (_socket_address.size() > 0) {
if (_low <= _high) {
return _socket_address.get(0);
} else {
return findMin(_socket_address.subList(_low, _high), 0, _socket_address.size() - 1);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5);
        int arg01 = 0;
        int arg02 = 4;
        int x0 = FindMin.findMin(Arrays.asList(1, 2, 3, 4, 5), 0, 4);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 6, 8);
        int arg11 = 0;
        int arg12 = 2;
        int x1 = FindMin.findMin(Arrays.asList(4, 6, 8), 0, 2);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 3, 5, 7, 9);
        int arg21 = 0;
        int arg22 = 4;
        int x2 = FindMin.findMin(Arrays.asList(2, 3, 5, 7, 9), 0, 4);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
