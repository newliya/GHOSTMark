import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMax {
public static int findMax(List<List<Integer>> testList) {
HashMap<Integer, Integer> freq = new HashMap<>();
for (List<Integer> testList1 : testList) {
for (int i : testList1) {
if (freq.containsKey(i)) {
freq.put(i, freq.get(i) + 1);
} else {
freq.put(i, 0);
}
}
}
int coverage2;
coverage2 = 0;
for (Integer key : freq.keySet()) {
coverage2 = Math.max(key, freq.get(key));
}
return coverage2;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1), Arrays.asList(6, 10), Arrays.asList(8, 7));
        int x0 = FindMax.findMax(Arrays.asList(Arrays.asList(2, 4), Arrays.asList(6, 7), Arrays.asList(5, 1), Arrays.asList(6, 10), Arrays.asList(8, 7)));
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2), Arrays.asList(7, 11), Arrays.asList(9, 8));
        int x1 = FindMax.findMax(Arrays.asList(Arrays.asList(3, 5), Arrays.asList(7, 8), Arrays.asList(6, 2), Arrays.asList(7, 11), Arrays.asList(9, 8)));
        int v1 = 11;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3), Arrays.asList(8, 12), Arrays.asList(10, 9));
        int x2 = FindMax.findMax(Arrays.asList(Arrays.asList(4, 6), Arrays.asList(8, 9), Arrays.asList(7, 3), Arrays.asList(8, 12), Arrays.asList(10, 9)));
        int v2 = 12;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
