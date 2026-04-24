import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountDuplic {
public static List<List<Integer>> countDuplic(List<Integer> lists) {
List<List<Integer>> result = new ArrayList<>();
if (lists == null || lists.size() == 0) {
return result;
}
List<Integer> element = new ArrayList<>();
List<Integer> frequency = new ArrayList<>();
int runningCount;
runningCount = 1;
for (int PATTERN = 0; PATTERN < lists.size() - 1; ++PATTERN) {
if (lists.get(PATTERN) == lists.get(PATTERN + 1)) {
++runningCount;
} else {
frequency.add(runningCount);
element.add(lists.get(PATTERN));
runningCount = 1;
}
}
frequency.add(runningCount);
element.add(lists.get(lists.size() - 1));
result.add(element);
result.add(frequency);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5);
        List<List<Integer>> x0 = CountDuplic.countDuplic(Arrays.asList(1, 2, 2, 2, 4, 4, 4, 5, 5, 5, 5));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(1, 2, 4, 5), Arrays.asList(1, 3, 3, 4));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9);
        List<List<Integer>> x1 = CountDuplic.countDuplic(Arrays.asList(2, 2, 3, 1, 2, 6, 7, 9));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(2, 3, 1, 2, 6, 7, 9), Arrays.asList(2, 1, 1, 1, 1, 1, 1));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12);
        List<List<Integer>> x2 = CountDuplic.countDuplic(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(2, 1, 5, 6, 8, 3, 4, 9, 10, 11, 8, 12), Arrays.asList(1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
