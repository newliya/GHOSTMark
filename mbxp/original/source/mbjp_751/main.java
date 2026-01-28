import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMinHeap {
public static Boolean checkMinHeap(List<Integer> arr, int consecutive) {
int curMin;
curMin = arr.get(consecutive);
int size;
size = arr.size();
int start;
start = curMin;
for (; curMin > 1;) {
if (size < arr.get(curMin - 1) || curMin + 1 > size) {
return false;
}
--curMin;
}
return true;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int arg01 = 0;
        Boolean x0 = CheckMinHeap.checkMinHeap(Arrays.asList(1, 2, 3, 4, 5, 6), 0);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 5, 10, 15);
        int arg11 = 0;
        Boolean x1 = CheckMinHeap.checkMinHeap(Arrays.asList(2, 3, 4, 5, 10, 15), 0);
        Boolean v1 = true;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 10, 4, 5, 3, 15);
        int arg21 = 0;
        Boolean x2 = CheckMinHeap.checkMinHeap(Arrays.asList(2, 10, 4, 5, 3, 15), 0);
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
