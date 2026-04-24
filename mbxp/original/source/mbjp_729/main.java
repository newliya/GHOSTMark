import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddList {
public static List<Integer> addList(List<Integer> _nums1, List<Integer> _nums2) {
ArrayList<Integer> _list = new ArrayList<Integer>();
if (_nums1 == null || _nums2 == null) {
return _list;
}
for (int _digits = 0; _digits < _nums1.size(); ++_digits) {
_list.add(_nums1.get(_digits) + _nums2.get(_digits));
}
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        List<Integer> arg01 = Arrays.asList(4, 5, 6);
        List<Integer> x0 = AddList.addList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));
        List<Integer> v0 = Arrays.asList(5, 7, 9);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2);
        List<Integer> arg11 = Arrays.asList(3, 4);
        List<Integer> x1 = AddList.addList(Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> v1 = Arrays.asList(4, 6);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 20);
        List<Integer> arg21 = Arrays.asList(50, 70);
        List<Integer> x2 = AddList.addList(Arrays.asList(10, 20), Arrays.asList(50, 70));
        List<Integer> v2 = Arrays.asList(60, 90);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
