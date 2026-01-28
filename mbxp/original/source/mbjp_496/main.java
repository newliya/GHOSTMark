import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class HeapQueueSmallest {
public static List<Integer> heapQueueSmallest(List<Integer> nums, int selectableChannel) {
if (nums == null || nums.isEmpty() || nums.size() == 0) {
return Collections.emptyList();
}
List<Integer> list = new ArrayList<Integer>();
Collections.sort(nums);
for (int i = 0; i < selectableChannel; ++i) {
list.add(nums.get(i));
}
return list;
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
        List<Integer> arg00 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        int arg01 = 3;
        List<Integer> x0 = HeapQueueSmallest.heapQueueSmallest(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58), 3);
        List<Integer> v0 = Arrays.asList(14, 22, 25);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        int arg11 = 2;
        List<Integer> x1 = HeapQueueSmallest.heapQueueSmallest(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58), 2);
        List<Integer> v1 = Arrays.asList(14, 22);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 22, 58);
        int arg21 = 5;
        List<Integer> x2 = HeapQueueSmallest.heapQueueSmallest(Arrays.asList(25, 35, 22, 85, 14, 65, 75, 22, 58), 5);
        List<Integer> v2 = Arrays.asList(14, 22, 22, 25, 35);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
