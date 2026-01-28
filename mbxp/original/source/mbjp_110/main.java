import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ExtractMissing {
public static List<List<Integer>> extractMissing(List<List<Integer>> testList, int position1, int stopVal) {
List<List<Integer>> res = new ArrayList<>();
for (List<Integer> sub : testList) {
if (sub.get(0) > position1) {
List<Integer> range = new ArrayList<>();
range.add(position1);
range.add(sub.get(0));
res.add(range);
position1 = sub.get(1);
}
if (position1 < stopVal) {
res.add(new ArrayList<>(Arrays.asList(position1, stopVal)));
}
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(6, 9), Arrays.asList(15, 34), Arrays.asList(48, 70));
        int arg01 = 2;
        int arg02 = 100;
        List<List<Integer>> x0 = ExtractMissing.extractMissing(Arrays.asList(Arrays.asList(6, 9), Arrays.asList(15, 34), Arrays.asList(48, 70)), 2, 100);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(2, 6), Arrays.asList(9, 100), Arrays.asList(9, 15), Arrays.asList(34, 100), Arrays.asList(34, 48), Arrays.asList(70, 100));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(7, 2), Arrays.asList(15, 19), Arrays.asList(38, 50));
        int arg11 = 5;
        int arg12 = 60;
        List<List<Integer>> x1 = ExtractMissing.extractMissing(Arrays.asList(Arrays.asList(7, 2), Arrays.asList(15, 19), Arrays.asList(38, 50)), 5, 60);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(5, 7), Arrays.asList(2, 60), Arrays.asList(2, 15), Arrays.asList(19, 60), Arrays.asList(19, 38), Arrays.asList(50, 60));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 2), Arrays.asList(15, 19), Arrays.asList(38, 50));
        int arg21 = 1;
        int arg22 = 52;
        List<List<Integer>> x2 = ExtractMissing.extractMissing(Arrays.asList(Arrays.asList(7, 2), Arrays.asList(15, 19), Arrays.asList(38, 50)), 1, 52);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(1, 7), Arrays.asList(2, 52), Arrays.asList(2, 15), Arrays.asList(19, 52), Arrays.asList(19, 38), Arrays.asList(50, 52));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
