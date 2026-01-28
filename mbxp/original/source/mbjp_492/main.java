import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class BinarySearch {
public static Boolean binarySearch(List<Integer> _item_list, int _electrical) {
for (int _i = 0; _i < _item_list.size(); ++_i) {
if (_item_list.get(_i) == _electrical) {
return true;
}
}
return false;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 5, 8);
        int arg01 = 6;
        Boolean x0 = BinarySearch.binarySearch(Arrays.asList(1, 2, 3, 5, 8), 6);
        Boolean v0 = false;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 8, 9, 10, 13);
        int arg11 = 10;
        Boolean x1 = BinarySearch.binarySearch(Arrays.asList(7, 8, 9, 10, 13), 10);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 13, 14, 19, 22, 36);
        int arg21 = 23;
        Boolean x2 = BinarySearch.binarySearch(Arrays.asList(11, 13, 14, 19, 22, 36), 23);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
