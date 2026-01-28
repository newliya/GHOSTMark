import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CombineLists {
public static List<Integer> combineLists(List<Integer> _num1, List<Integer> _a1_x) {
ArrayList<Integer> _list = new ArrayList<Integer>();
for (Integer _num : _num1) {
_list.add(_num);
}
for (Integer _num : _a1_x) {
_list.add(_num);
}
Collections.sort(_list);
ArrayList<Integer> _result = new ArrayList<Integer>();
for (int _i = 0; _i < _list.size(); ++_i) {
_result.add(_list.get(_i));
}
return _result;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5, 7, 9, 11);
        List<Integer> arg01 = Arrays.asList(0, 2, 4, 6, 8, 10);
        List<Integer> x0 = CombineLists.combineLists(Arrays.asList(1, 3, 5, 7, 9, 11), Arrays.asList(0, 2, 4, 6, 8, 10));
        List<Integer> v0 = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 5, 6, 8, 9);
        List<Integer> arg11 = Arrays.asList(2, 5, 7, 11);
        List<Integer> x1 = CombineLists.combineLists(Arrays.asList(1, 3, 5, 6, 8, 9), Arrays.asList(2, 5, 7, 11));
        List<Integer> v1 = Arrays.asList(1, 2, 3, 5, 5, 6, 7, 8, 9, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 3, 7);
        List<Integer> arg21 = Arrays.asList(2, 4, 6);
        List<Integer> x2 = CombineLists.combineLists(Arrays.asList(1, 3, 7), Arrays.asList(2, 4, 6));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 6, 7);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
