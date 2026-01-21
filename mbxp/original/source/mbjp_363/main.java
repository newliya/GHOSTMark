import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class AddKElement {
public static List<List<Integer>> addKElement(List<List<Integer>> testList, int decomissionedReplicas) {
List<List<Integer>> list = new ArrayList<>();
for (List<Integer> l : testList) {
ArrayList<Integer> tempList = new ArrayList<Integer>();
for (int i : l) {
tempList.add(i + decomissionedReplicas);
}
list.add(tempList);
}
return list;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 3, 4), Arrays.asList(2, 4, 6), Arrays.asList(3, 8, 1));
        int arg01 = 4;
        List<List<Integer>> x0 = AddKElement.addKElement(Arrays.asList(Arrays.asList(1, 3, 4), Arrays.asList(2, 4, 6), Arrays.asList(3, 8, 1)), 4);
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(5, 7, 8), Arrays.asList(6, 8, 10), Arrays.asList(7, 12, 5));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(7, 8, 9));
        int arg11 = 8;
        List<List<Integer>> x1 = AddKElement.addKElement(Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(7, 8, 9)), 8);
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(9, 10, 11), Arrays.asList(12, 13, 14), Arrays.asList(15, 16, 17));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(11, 12, 13), Arrays.asList(14, 15, 16), Arrays.asList(17, 18, 19));
        int arg21 = 9;
        List<List<Integer>> x2 = AddKElement.addKElement(Arrays.asList(Arrays.asList(11, 12, 13), Arrays.asList(14, 15, 16), Arrays.asList(17, 18, 19)), 9);
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(20, 21, 22), Arrays.asList(23, 24, 25), Arrays.asList(26, 27, 28));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
