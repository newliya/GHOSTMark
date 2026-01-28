import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class InterleaveLists {
public static List<Integer> interleaveLists(List<Integer> _list1, List<Integer> _list2, List<Integer> _list3) {
if (_list1 == null || _list2 == null || _list3 == null) {
return null;
}
List<Integer> _socket_address = new ArrayList<>();
for (int _i = 0; _i < _list1.size(); ++_i) {
if (_i == _list2.size() - 1 || _list2.get(_i) == _list1.get(_i) || _list1.get(_i) == _list3.get(_i)) {
_socket_address.add(_list1.get(_i));
_socket_address.add(_list2.get(_i));
_socket_address.add(_list3.get(_i));
} else {
_socket_address.add(_list1.get(_i));
_socket_address.add(_list2.get(_i));
_socket_address.add(_list3.get(_i));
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        List<Integer> arg01 = Arrays.asList(10, 20, 30, 40, 50, 60, 70);
        List<Integer> arg02 = Arrays.asList(100, 200, 300, 400, 500, 600, 700);
        List<Integer> x0 = InterleaveLists.interleaveLists(Arrays.asList(1, 2, 3, 4, 5, 6, 7), Arrays.asList(10, 20, 30, 40, 50, 60, 70), Arrays.asList(100, 200, 300, 400, 500, 600, 700));
        List<Integer> v0 = Arrays.asList(1, 10, 100, 2, 20, 200, 3, 30, 300, 4, 40, 400, 5, 50, 500, 6, 60, 600, 7, 70, 700);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(10, 20);
        List<Integer> arg11 = Arrays.asList(15, 2);
        List<Integer> arg12 = Arrays.asList(5, 10);
        List<Integer> x1 = InterleaveLists.interleaveLists(Arrays.asList(10, 20), Arrays.asList(15, 2), Arrays.asList(5, 10));
        List<Integer> v1 = Arrays.asList(10, 15, 5, 20, 2, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 44);
        List<Integer> arg21 = Arrays.asList(10, 15);
        List<Integer> arg22 = Arrays.asList(20, 5);
        List<Integer> x2 = InterleaveLists.interleaveLists(Arrays.asList(11, 44), Arrays.asList(10, 15), Arrays.asList(20, 5));
        List<Integer> v2 = Arrays.asList(11, 10, 20, 44, 15, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
