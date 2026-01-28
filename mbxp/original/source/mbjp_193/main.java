import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveTuple {
public static List<Integer> removeTuple(List<Integer> testTup) {
Set<Integer> set = new HashSet<Integer>();
for (Integer i : testTup) {
if (!set.contains(i)) {
set.add(i);
}
}
List<Integer> answer = new ArrayList<Integer>();
for (Integer hDFSOutputSwitcher : set) {
answer.add(hDFSOutputSwitcher);
}
Collections.sort(answer);
return answer;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 5, 2, 3, 5, 1, 1, 3);
        List<Integer> x0 = RemoveTuple.removeTuple(Arrays.asList(1, 3, 5, 2, 3, 5, 1, 1, 3));
        List<Integer> v0 = Arrays.asList(1, 2, 3, 5);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3, 4, 4, 5, 6, 6, 7, 8, 8);
        List<Integer> x1 = RemoveTuple.removeTuple(Arrays.asList(2, 3, 4, 4, 5, 6, 6, 7, 8, 8));
        List<Integer> v1 = Arrays.asList(2, 3, 4, 5, 6, 7, 8);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 12, 13, 11, 11, 12, 14, 13);
        List<Integer> x2 = RemoveTuple.removeTuple(Arrays.asList(11, 12, 13, 11, 11, 12, 14, 13));
        List<Integer> v2 = Arrays.asList(11, 12, 13, 14);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
