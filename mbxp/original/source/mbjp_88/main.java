import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FreqCount {
public static HashMap<Integer, Integer> freqCount(List<Integer> _list1) {
HashMap<Integer, Integer> _socket_address = new HashMap<>();
for (int _i = 0; _i < _list1.size(); ++_i) {
_socket_address.put(_list1.get(_i), _socket_address.getOrDefault(_list1.get(_i), 0) + 1);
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
        List<Integer> arg00 = Arrays.asList(10, 10, 10, 10, 20, 20, 20, 20, 40, 40, 50, 50, 30);
        HashMap<Integer, Integer> x0 = FreqCount.freqCount(Arrays.asList(10, 10, 10, 10, 20, 20, 20, 20, 40, 40, 50, 50, 30));
        HashMap<Integer, Integer> v0 = new HashMap(){{put(10, 4);put(20, 4);put(40, 2);put(50, 2);put(30, 1);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 3, 2, 4, 1, 3, 1, 4);
        HashMap<Integer, Integer> x1 = FreqCount.freqCount(Arrays.asList(1, 2, 3, 4, 3, 2, 4, 1, 3, 1, 4));
        HashMap<Integer, Integer> v1 = new HashMap(){{put(1, 3);put(2, 2);put(3, 3);put(4, 3);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 6, 7, 4, 9, 10, 4, 5, 6, 7, 9, 5);
        HashMap<Integer, Integer> x2 = FreqCount.freqCount(Arrays.asList(5, 6, 7, 4, 9, 10, 4, 5, 6, 7, 9, 5));
        HashMap<Integer, Integer> v2 = new HashMap(){{put(10, 1);put(5, 3);put(6, 2);put(7, 2);put(4, 2);put(9, 2);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
