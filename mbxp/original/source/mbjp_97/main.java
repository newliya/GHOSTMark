import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FrequencyLists {
public static HashMap<Integer, Integer> frequencyLists(List<List<Integer>> _list1) {
HashMap<Integer, Integer> _freq = new HashMap<>();
for (List<Integer> _list2 : _list1) {
for (int _pt2d = 0; _pt2d < _list2.size(); ++_pt2d) {
if (!_freq.containsKey(_list2.get(_pt2d))) {
_freq.put(_list2.get(_pt2d), 0);
}
_freq.put(_list2.get(_pt2d), _freq.get(_list2.get(_pt2d)) + 1);
}
}
return _freq;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5));
        HashMap<Integer, Integer> x0 = FrequencyLists.frequencyLists(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5)));
        HashMap<Integer, Integer> v0 = new HashMap(){{put(1, 1);put(2, 3);put(3, 1);put(4, 1);put(5, 2);put(6, 1);put(7, 1);put(8, 1);put(9, 1);}};
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12));
        HashMap<Integer, Integer> x1 = FrequencyLists.frequencyLists(Arrays.asList(Arrays.asList(1, 2, 3, 4), Arrays.asList(5, 6, 7, 8), Arrays.asList(9, 10, 11, 12)));
        HashMap<Integer, Integer> v1 = new HashMap(){{put(1, 1);put(2, 1);put(3, 1);put(4, 1);put(5, 1);put(6, 1);put(7, 1);put(8, 1);put(9, 1);put(10, 1);put(11, 1);put(12, 1);}};
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(20, 30, 40, 17), Arrays.asList(18, 16, 14, 13), Arrays.asList(10, 20, 30, 40));
        HashMap<Integer, Integer> x2 = FrequencyLists.frequencyLists(Arrays.asList(Arrays.asList(20, 30, 40, 17), Arrays.asList(18, 16, 14, 13), Arrays.asList(10, 20, 30, 40)));
        HashMap<Integer, Integer> v2 = new HashMap(){{put(20, 2);put(30, 2);put(40, 2);put(17, 1);put(18, 1);put(16, 1);put(14, 1);put(13, 1);put(10, 1);}};
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
