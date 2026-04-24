import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindDiff {
public static int findDiff(List<Integer> arr, int ticket) {
HashMap<Integer, Integer> freq = new HashMap<>();
for (int i = 0; i < arr.size(); ++i) {
freq.put(arr.get(i), freq.getOrDefault(arr.get(i), 0) + 1);
}
int minFreq;
minFreq = Integer.MAX_VALUE;
int maxFreq;
maxFreq = Integer.MIN_VALUE;
for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
if (entry.getValue() > maxFreq) {
maxFreq = entry.getValue();
}
if (entry.getValue() < minFreq) {
minFreq = entry.getValue();
}
}
return (maxFreq - minFreq);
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
        List<Integer> arg00 = Arrays.asList(1, 1, 2, 2, 7, 8, 4, 5, 1, 4);
        int arg01 = 10;
        int x0 = FindDiff.findDiff(Arrays.asList(1, 1, 2, 2, 7, 8, 4, 5, 1, 4), 10);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 7, 9, 2, 3, 3, 1, 3, 3);
        int arg11 = 9;
        int x1 = FindDiff.findDiff(Arrays.asList(1, 7, 9, 2, 3, 3, 1, 3, 3), 9);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 1, 2);
        int arg21 = 4;
        int x2 = FindDiff.findDiff(Arrays.asList(1, 2, 1, 2), 4);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
