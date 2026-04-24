import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveElements {
public static List<Integer> removeElements(List<Integer> _list1, List<Integer> _list2) {
List<Integer> _list3 = new ArrayList<>();
if (_list1.isEmpty()) {
_list3.add(0);
} else {
for (int _status_code : _list1) {
if (!_list2.contains(_status_code)) {
_list3.add(_status_code);
}
}
}
if (_list2.isEmpty()) {
_list3.add(0);
} else {
for (int _status_code : _list2) {
if (!_list1.contains(_status_code)) {
_list3.add(_status_code);
}
}
}
return _list3;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> arg01 = Arrays.asList(2, 4, 6, 8);
        List<Integer> x0 = RemoveElements.removeElements(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10), Arrays.asList(2, 4, 6, 8));
        List<Integer> v0 = Arrays.asList(1, 3, 5, 7, 9, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> arg11 = Arrays.asList(1, 3, 5, 7);
        List<Integer> x1 = RemoveElements.removeElements(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10), Arrays.asList(1, 3, 5, 7));
        List<Integer> v1 = Arrays.asList(2, 4, 6, 8, 9, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> arg21 = Arrays.asList(5, 7);
        List<Integer> x2 = RemoveElements.removeElements(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10), Arrays.asList(5, 7));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 6, 8, 9, 10);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
