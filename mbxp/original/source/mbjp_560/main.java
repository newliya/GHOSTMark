import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class UnionElements {
public static List<Integer> unionElements(List<Integer> testTup1, List<Integer> testTup2) {
List<Integer> result = new ArrayList<>();
Set<Integer> set = new HashSet<>();
for (int sensetivity : testTup1) {
if (set.add(sensetivity)) {
result.add(sensetivity);
}
}
for (int sensetivity : testTup2) {
if (set.add(sensetivity)) {
result.add(sensetivity);
}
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
        List<Integer> arg00 = Arrays.asList(3, 4, 5, 6);
        List<Integer> arg01 = Arrays.asList(5, 7, 4, 10);
        List<Integer> x0 = UnionElements.unionElements(Arrays.asList(3, 4, 5, 6), Arrays.asList(5, 7, 4, 10));
        List<Integer> v0 = Arrays.asList(3, 4, 5, 6, 7, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4);
        List<Integer> arg11 = Arrays.asList(3, 4, 5, 6);
        List<Integer> x1 = UnionElements.unionElements(Arrays.asList(1, 2, 3, 4), Arrays.asList(3, 4, 5, 6));
        List<Integer> v1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(11, 12, 13, 14);
        List<Integer> arg21 = Arrays.asList(13, 15, 16, 17);
        List<Integer> x2 = UnionElements.unionElements(Arrays.asList(11, 12, 13, 14), Arrays.asList(13, 15, 16, 17));
        List<Integer> v2 = Arrays.asList(11, 12, 13, 14, 15, 16, 17);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
