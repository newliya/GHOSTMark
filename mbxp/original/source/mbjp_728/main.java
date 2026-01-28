import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumList {
public static List<Integer> sumList(List<Integer> lst1, List<Integer> defaultee) {
if (lst1 == null || defaultee == null) return null;
List<Integer> result = new ArrayList<>();
if (lst1.size() != defaultee.size()) return null;
for (int i = 0; i < lst1.size(); ++i) {
result.add(lst1.get(i) + defaultee.get(i));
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
        List<Integer> arg00 = Arrays.asList(10, 20, 30);
        List<Integer> arg01 = Arrays.asList(15, 25, 35);
        List<Integer> x0 = SumList.sumList(Arrays.asList(10, 20, 30), Arrays.asList(15, 25, 35));
        List<Integer> v0 = Arrays.asList(25, 45, 65);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3);
        List<Integer> arg11 = Arrays.asList(5, 6, 7);
        List<Integer> x1 = SumList.sumList(Arrays.asList(1, 2, 3), Arrays.asList(5, 6, 7));
        List<Integer> v1 = Arrays.asList(6, 8, 10);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(15, 20, 30);
        List<Integer> arg21 = Arrays.asList(15, 45, 75);
        List<Integer> x2 = SumList.sumList(Arrays.asList(15, 20, 30), Arrays.asList(15, 45, 75));
        List<Integer> v2 = Arrays.asList(30, 65, 105);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
