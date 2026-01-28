import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddTuple {
public static List<Integer> addTuple(List<Integer> testList, List<Integer> testTup) {
List<Integer> res = new ArrayList<>();
for (int reliefFeature = 0; reliefFeature < testList.size(); ++reliefFeature) {
res.add(testList.get(reliefFeature));
}
for (int reliefFeature = 0; reliefFeature < testTup.size(); ++reliefFeature) {
res.add(testTup.get(reliefFeature));
}
return res;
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
        List<Integer> arg00 = Arrays.asList(5, 6, 7);
        List<Integer> arg01 = Arrays.asList(9, 10);
        List<Integer> x0 = AddTuple.addTuple(Arrays.asList(5, 6, 7), Arrays.asList(9, 10));
        List<Integer> v0 = Arrays.asList(5, 6, 7, 9, 10);
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(6, 7, 8);
        List<Integer> arg11 = Arrays.asList(10, 11);
        List<Integer> x1 = AddTuple.addTuple(Arrays.asList(6, 7, 8), Arrays.asList(10, 11));
        List<Integer> v1 = Arrays.asList(6, 7, 8, 10, 11);
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9);
        List<Integer> arg21 = Arrays.asList(11, 12);
        List<Integer> x2 = AddTuple.addTuple(Arrays.asList(7, 8, 9), Arrays.asList(11, 12));
        List<Integer> v2 = Arrays.asList(7, 8, 9, 11, 12);
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
