import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RawHeap {
public static List<Integer> rawHeap(List<Integer> _rawheap) {
PriorityQueue<Integer> _completedtime = new PriorityQueue<>(_rawheap);
return new ArrayList<>(_completedtime);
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
        List<Integer> arg00 = Arrays.asList(25, 44, 68, 21, 39, 23, 89);
        List<Integer> x0 = RawHeap.rawHeap(Arrays.asList(25, 44, 68, 21, 39, 23, 89));
        List<Integer> v0 = Arrays.asList(21, 25, 23, 44, 39, 68, 89);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        List<Integer> x1 = RawHeap.rawHeap(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58));
        List<Integer> v1 = Arrays.asList(14, 25, 22, 25, 35, 65, 75, 85, 58);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(4, 5, 6, 2);
        List<Integer> x2 = RawHeap.rawHeap(Arrays.asList(4, 5, 6, 2));
        List<Integer> v2 = Arrays.asList(2, 4, 6, 5);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
