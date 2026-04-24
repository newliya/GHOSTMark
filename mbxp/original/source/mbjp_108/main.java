import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MergeSortedList {
public static List<Integer> mergeSortedList(List<Integer> num1, List<Integer> num2, List<Integer> num3) {
List<Integer> result = new ArrayList<>();
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
for (int WRAP = 0; WRAP < num1.size(); ++WRAP) {
minHeap.add(num1.get(WRAP));
}
for (int WRAP = 0; WRAP < num2.size(); ++WRAP) {
minHeap.add(num2.get(WRAP));
}
for (int WRAP = 0; WRAP < num3.size(); ++WRAP) {
minHeap.add(num3.get(WRAP));
}
for (; !minHeap.isEmpty();) {
result.add(minHeap.poll());
}
return result;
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
        List<Integer> arg00 = Arrays.asList(25, 24, 15, 4, 5, 29, 110);
        List<Integer> arg01 = Arrays.asList(19, 20, 11, 56, 25, 233, 154);
        List<Integer> arg02 = Arrays.asList(24, 26, 54, 48);
        List<Integer> x0 = MergeSortedList.mergeSortedList(Arrays.asList(25, 24, 15, 4, 5, 29, 110), Arrays.asList(19, 20, 11, 56, 25, 233, 154), Arrays.asList(24, 26, 54, 48));
        List<Integer> v0 = Arrays.asList(4, 5, 11, 15, 19, 20, 24, 24, 25, 25, 26, 29, 48, 54, 56, 110, 154, 233);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 5, 6, 8, 9);
        List<Integer> arg11 = Arrays.asList(2, 5, 7, 11);
        List<Integer> arg12 = Arrays.asList(1, 4, 7, 8, 12);
        List<Integer> x1 = MergeSortedList.mergeSortedList(Arrays.asList(1, 3, 5, 6, 8, 9), Arrays.asList(2, 5, 7, 11), Arrays.asList(1, 4, 7, 8, 12));
        List<Integer> v1 = Arrays.asList(1, 1, 2, 3, 4, 5, 5, 6, 7, 7, 8, 8, 9, 11, 12);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1);
        List<Integer> arg21 = Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58);
        List<Integer> arg22 = Arrays.asList(12, 74, 9, 50, 61, 41);
        List<Integer> x2 = MergeSortedList.mergeSortedList(Arrays.asList(18, 14, 10, 9, 8, 7, 9, 3, 2, 4, 1), Arrays.asList(25, 35, 22, 85, 14, 65, 75, 25, 58), Arrays.asList(12, 74, 9, 50, 61, 41));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 7, 8, 9, 9, 9, 10, 12, 14, 14, 18, 22, 25, 25, 35, 41, 50, 58, 61, 65, 74, 75, 85);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
