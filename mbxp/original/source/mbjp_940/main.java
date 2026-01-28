import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HeapSort {
public static List<Integer> heapSort(List<Integer> _status_msg_parse) {
if (_status_msg_parse == null) return null;
int _n;
_n = _status_msg_parse.size();
List<Integer> _list = new ArrayList<>(_status_msg_parse.size());
for (int _i = 0; _i < _n; ++_i) {
_list.add(_status_msg_parse.get(_i));
}
Collections.sort(_list);
return _list;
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
        List<Integer> arg00 = Arrays.asList(12, 2, 4, 5, 2, 3);
        List<Integer> x0 = HeapSort.heapSort(Arrays.asList(12, 2, 4, 5, 2, 3));
        List<Integer> v0 = Arrays.asList(2, 2, 3, 4, 5, 12);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(32, 14, 5, 6, 7, 19);
        List<Integer> x1 = HeapSort.heapSort(Arrays.asList(32, 14, 5, 6, 7, 19));
        List<Integer> v1 = Arrays.asList(5, 6, 7, 14, 19, 32);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(21, 15, 29, 78, 65);
        List<Integer> x2 = HeapSort.heapSort(Arrays.asList(21, 15, 29, 78, 65));
        List<Integer> v2 = Arrays.asList(15, 21, 29, 65, 78);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
