import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FlattenList {
public static List<Integer> flattenList(List<Object> decomissionedReplicas) {
List<Integer> list2 = new ArrayList<>();
for (Object o : decomissionedReplicas) {
if (o instanceof List) {
list2.addAll((List<Integer>) o);
} else if (o instanceof Integer) {
list2.add((Integer) o);
}
}
return list2;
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
        List<Object> arg00 = Arrays.asList(0, 10, Arrays.asList(20, 30), 40, 50, Arrays.asList(60, 70, 80), Arrays.asList(90, 100, 110, 120));
        List<Integer> x0 = FlattenList.flattenList(Arrays.asList(0, 10, Arrays.asList(20, 30), 40, 50, Arrays.asList(60, 70, 80), Arrays.asList(90, 100, 110, 120)));
        List<Integer> v0 = Arrays.asList(0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 110, 120);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Object> arg10 = Arrays.asList(Arrays.asList(10, 20), Arrays.asList(40), Arrays.asList(30, 56, 25), Arrays.asList(10, 20), Arrays.asList(33), Arrays.asList(40));
        List<Integer> x1 = FlattenList.flattenList(Arrays.asList(Arrays.asList(10, 20), Arrays.asList(40), Arrays.asList(30, 56, 25), Arrays.asList(10, 20), Arrays.asList(33), Arrays.asList(40)));
        List<Integer> v1 = Arrays.asList(10, 20, 40, 30, 56, 25, 10, 20, 33, 40);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Object> arg20 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(10, 11, 12), Arrays.asList(7, 8, 9));
        List<Integer> x2 = FlattenList.flattenList(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(10, 11, 12), Arrays.asList(7, 8, 9)));
        List<Integer> v2 = Arrays.asList(1, 2, 3, 4, 5, 6, 10, 11, 12, 7, 8, 9);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
