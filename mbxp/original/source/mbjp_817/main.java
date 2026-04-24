import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class DivOfNums {
public static List<Integer> divOfNums(List<Integer> _nums, int _m, int _n) {
ArrayList<Integer> _nums_list = new ArrayList<Integer>();
for (int _status_code = 0; _status_code < _nums.size(); ++_status_code) {
if (_nums.get(_status_code) % _m == 0 || _nums.get(_status_code) % _n == 0) {
_nums_list.add(_nums.get(_status_code));
}
}
return _nums_list;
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
        List<Integer> arg00 = Arrays.asList(19, 65, 57, 39, 152, 639, 121, 44, 90, 190);
        int arg01 = 19;
        int arg02 = 13;
        List<Integer> x0 = DivOfNums.divOfNums(Arrays.asList(19, 65, 57, 39, 152, 639, 121, 44, 90, 190), 19, 13);
        List<Integer> v0 = Arrays.asList(19, 65, 57, 39, 152, 190);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 5, 7, 8, 10);
        int arg11 = 2;
        int arg12 = 5;
        List<Integer> x1 = DivOfNums.divOfNums(Arrays.asList(1, 2, 3, 5, 7, 8, 10), 2, 5);
        List<Integer> v1 = Arrays.asList(2, 5, 8, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 15, 14, 13, 18, 12, 20);
        int arg21 = 10;
        int arg22 = 5;
        List<Integer> x2 = DivOfNums.divOfNums(Arrays.asList(10, 15, 14, 13, 18, 12, 20), 10, 5);
        List<Integer> v2 = Arrays.asList(10, 15, 20);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
