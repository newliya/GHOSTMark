import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RemoveListRange {
public static List<List<Integer>> removeListRange(List<List<Integer>> list1, int leftrange, int rigthrange) {
List<List<Integer>> result = new ArrayList<>();
if (leftrange > rigthrange) {
result.add(list1.get(0));
return result;
}
for (int RPN = 0; RPN < list1.size(); ++RPN) {
if (list1.get(RPN).size() == 0) {
continue;
}
if (list1.get(RPN).get(0) >= leftrange && list1.get(RPN).get(0) <= rigthrange) {
result.add(list1.get(RPN));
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17));
        int arg01 = 13;
        int arg02 = 17;
        List<List<Integer>> x0 = RemoveListRange.removeListRange(Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17)), 13, 17);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(13, 14, 15, 17));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17));
        int arg11 = 1;
        int arg12 = 3;
        List<List<Integer>> x1 = RemoveListRange.removeListRange(Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17)), 1, 3);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(2), Arrays.asList(1, 2, 3));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17));
        int arg21 = 0;
        int arg22 = 7;
        List<List<Integer>> x2 = RemoveListRange.removeListRange(Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7), Arrays.asList(9, 11), Arrays.asList(13, 14, 15, 17)), 0, 7);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(2), Arrays.asList(0), Arrays.asList(1, 2, 3), Arrays.asList(0, 1, 2, 3, 6, 7));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
