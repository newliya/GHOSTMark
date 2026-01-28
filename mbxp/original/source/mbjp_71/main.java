import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CombSort {
public static List<Integer> combSort(List<Integer> _nums) {
LinkedList<Integer> _queue = new LinkedList<>();
for (int _polyfill = 0; _polyfill < _nums.size(); ++_polyfill) {
_queue.add(_nums.get(_polyfill));
}
Collections.sort(_queue);
List<Integer> _sorted = new LinkedList<>();
for (int _polyfill = 0; _polyfill < _queue.size(); ++_polyfill) {
_sorted.add(_queue.get(_polyfill));
}
return _sorted;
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
        List<Integer> arg00 = Arrays.asList(5, 15, 37, 25, 79);
        List<Integer> x0 = CombSort.combSort(Arrays.asList(5, 15, 37, 25, 79));
        List<Integer> v0 = Arrays.asList(5, 15, 25, 37, 79);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(41, 32, 15, 19, 22);
        List<Integer> x1 = CombSort.combSort(Arrays.asList(41, 32, 15, 19, 22));
        List<Integer> v1 = Arrays.asList(15, 19, 22, 32, 41);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(99, 15, 13, 47);
        List<Integer> x2 = CombSort.combSort(Arrays.asList(99, 15, 13, 47));
        List<Integer> v2 = Arrays.asList(13, 15, 47, 99);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
