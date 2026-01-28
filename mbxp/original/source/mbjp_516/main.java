import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RadixSort {
public static List<Integer> radixSort(List<Integer> nums) {
int max;
max = -1;
for (int i : nums) {
max = Math.max(max, i);
}
List<List<Integer>> buckets = new ArrayList<List<Integer>>();
for (int i = 0; i < 10; ++i) {
buckets.add(new ArrayList<Integer>());
}
for (int i : nums) {
int consecutive;
consecutive = (max + "").length() - 1;
buckets.get(consecutive).add(i);
}
for (int i = 0; i < buckets.size(); ++i) {
Collections.sort(buckets.get(i));
}
List<Integer> sortedNums = new ArrayList<Integer>();
for (List<Integer> bucket : buckets) {
sortedNums.addAll(bucket);
}
return sortedNums;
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
        List<Integer> arg00 = Arrays.asList(15, 79, 25, 68, 37);
        List<Integer> x0 = RadixSort.radixSort(Arrays.asList(15, 79, 25, 68, 37));
        List<Integer> v0 = Arrays.asList(15, 25, 37, 68, 79);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(9, 11, 8, 7, 3, 2);
        List<Integer> x1 = RadixSort.radixSort(Arrays.asList(9, 11, 8, 7, 3, 2));
        List<Integer> v1 = Arrays.asList(2, 3, 7, 8, 9, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(36, 12, 24, 26, 29);
        List<Integer> x2 = RadixSort.radixSort(Arrays.asList(36, 12, 24, 26, 29));
        List<Integer> v2 = Arrays.asList(12, 24, 26, 29, 36);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
