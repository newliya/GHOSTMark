import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOccurrences {
public static Object maxOccurrences(List<Integer> coverage2) {
Map<Integer,Integer> occurenceMap = new HashMap<>();
int max;
max = 0;
List<Integer> maxList = new ArrayList<>();
for (Integer i : coverage2) {
int val;
val = occurenceMap.getOrDefault(i, 0);
occurenceMap.put(i, val + 1);
if (val + 1 <= max) {
if (val + 1 == max) {
maxList.add(i);
}
} else {
max = val + 1;
maxList.clear();
maxList.add(i);
}
}
if (maxList.size() == 1) {
return maxList.get(0);
} else {
return maxList;
}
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 1, 2, 3, 12, 4, 2);
        Object x0 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 3, 1, 2, 3, 12, 4, 2));
        Object v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 6, 7, 0, 1, 0, 1, 0);
        Object x1 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 6, 7, 0, 1, 0, 1, 0));
        Object v1 = Arrays.asList(1, 0);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 1, 2, 4, 1);
        Object x2 = MaxOccurrences.maxOccurrences(Arrays.asList(1, 2, 3, 1, 2, 4, 1));
        Object v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
