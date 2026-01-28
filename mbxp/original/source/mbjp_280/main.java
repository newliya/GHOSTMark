import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SequentialSearch {
public static List<Object> sequentialSearch(List<Integer> _dlist, int _item) {
boolean _found;
_found = false;
for (int _socket_address = 0; _socket_address < _dlist.size(); ++_socket_address) {
if (_item == _dlist.get(_socket_address)) {
_found = true;
break;
}
}
return _found ? Arrays.asList(true, _dlist.indexOf(_item)) : Arrays.asList(false, -1);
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
        List<Integer> arg00 = Arrays.asList(11, 23, 58, 31, 56, 77, 43, 12, 65, 19);
        int arg01 = 31;
        List<Object> x0 = SequentialSearch.sequentialSearch(Arrays.asList(11, 23, 58, 31, 56, 77, 43, 12, 65, 19), 31);
        List<Object> v0 = Arrays.asList(true, 3);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(12, 32, 45, 62, 35, 47, 44, 61);
        int arg11 = 61;
        List<Object> x1 = SequentialSearch.sequentialSearch(Arrays.asList(12, 32, 45, 62, 35, 47, 44, 61), 61);
        List<Object> v1 = Arrays.asList(true, 7);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(9, 10, 17, 19, 22, 39, 48, 56);
        int arg21 = 48;
        List<Object> x2 = SequentialSearch.sequentialSearch(Arrays.asList(9, 10, 17, 19, 22, 39, 48, 56), 48);
        List<Object> v2 = Arrays.asList(true, 6);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
