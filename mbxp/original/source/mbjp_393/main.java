import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxLengthList {
public static List<Object> maxLengthList(List<List<Integer>> _input_list) {
List<Object> _result = new ArrayList<>();
List<Integer> _electrical = new ArrayList<>();
for (List<Integer> _list : _input_list) {
if (_list.size() > _electrical.size()) {
_electrical = _list;
}
}
_result.add(_electrical.size());
_result.add(_electrical);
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17));
        List<Object> x0 = MaxLengthList.maxLengthList(Arrays.asList(Arrays.asList(0), Arrays.asList(1, 3), Arrays.asList(5, 7), Arrays.asList(9, 11), Arrays.asList(13, 15, 17)));
        List<Object> v0 = Arrays.asList(3, Arrays.asList(13, 15, 17));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(1, 2, 3, 4), Arrays.asList(1, 2, 3), Arrays.asList(1, 2), Arrays.asList(1));
        List<Object> x1 = MaxLengthList.maxLengthList(Arrays.asList(Arrays.asList(1, 2, 3, 4, 5), Arrays.asList(1, 2, 3, 4), Arrays.asList(1, 2, 3), Arrays.asList(1, 2), Arrays.asList(1)));
        List<Object> v1 = Arrays.asList(5, Arrays.asList(1, 2, 3, 4, 5));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9), Arrays.asList(10, 11, 12));
        List<Object> x2 = MaxLengthList.maxLengthList(Arrays.asList(Arrays.asList(3, 4, 5), Arrays.asList(6, 7, 8, 9), Arrays.asList(10, 11, 12)));
        List<Object> v2 = Arrays.asList(4, Arrays.asList(6, 7, 8, 9));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
