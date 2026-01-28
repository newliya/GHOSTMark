import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SplitArr {
public static List<Integer> splitArr(List<Integer> _a, int _status_msg_parse, int _k) {
List<Integer> _list = new ArrayList<>();
for (int _i = 0; _i < _status_msg_parse; ++_i) {
int _j;
_j = (_i + _k) % _a.size();
_list.add(_a.get(_j));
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
        List<Integer> arg00 = Arrays.asList(12, 10, 5, 6, 52, 36);
        int arg01 = 6;
        int arg02 = 2;
        List<Integer> x0 = SplitArr.splitArr(Arrays.asList(12, 10, 5, 6, 52, 36), 6, 2);
        List<Integer> v0 = Arrays.asList(5, 6, 52, 36, 12, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        int arg11 = 4;
        int arg12 = 1;
        List<Integer> x1 = SplitArr.splitArr(Arrays.asList(1, 2, 3, 4), 4, 1);
        List<Integer> v1 = Arrays.asList(2, 3, 4, 1);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7);
        int arg21 = 8;
        int arg22 = 3;
        List<Integer> x2 = SplitArr.splitArr(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7), 8, 3);
        List<Integer> v2 = Arrays.asList(3, 4, 5, 6, 7, 0, 1, 2);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
