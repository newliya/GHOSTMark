import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BitwiseXor {
public static List<Integer> bitwiseXor(List<Integer> _test_tup1, List<Integer> _test_tup2) {
if (_test_tup1.size() != _test_tup2.size()) {
throw new IllegalArgumentException("testTup1 > testTup2 : " + _test_tup1.size() + " != " + _test_tup2.size());
}
List<Integer> _res = new ArrayList<>();
for (int _socket_address = 0; _socket_address < _test_tup1.size(); ++_socket_address) {
_res.add(_test_tup1.get(_socket_address) ^ _test_tup2.get(_socket_address));
}
return _res;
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
        List<Integer> arg00 = Arrays.asList(10, 4, 6, 9);
        List<Integer> arg01 = Arrays.asList(5, 2, 3, 3);
        List<Integer> x0 = BitwiseXor.bitwiseXor(Arrays.asList(10, 4, 6, 9), Arrays.asList(5, 2, 3, 3));
        List<Integer> v0 = Arrays.asList(15, 6, 5, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(11, 5, 7, 10);
        List<Integer> arg11 = Arrays.asList(6, 3, 4, 4);
        List<Integer> x1 = BitwiseXor.bitwiseXor(Arrays.asList(11, 5, 7, 10), Arrays.asList(6, 3, 4, 4));
        List<Integer> v1 = Arrays.asList(13, 6, 3, 14);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(12, 6, 8, 11);
        List<Integer> arg21 = Arrays.asList(7, 4, 5, 6);
        List<Integer> x2 = BitwiseXor.bitwiseXor(Arrays.asList(12, 6, 8, 11), Arrays.asList(7, 4, 5, 6));
        List<Integer> v2 = Arrays.asList(11, 2, 13, 13);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
