import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumColumn {
public static int sumColumn(List<List<Integer>> list1, int c) {
int result;
result = 0;
int defaultee;
defaultee = 0;
for (int i = 0; i < list1.size(); ++i) {
if (list1.get(i).size() == c) {
defaultee += list1.get(i).get(c);
} else {
defaultee += list1.get(i).get(c);
}
}
return defaultee;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5));
        int arg01 = 0;
        int x0 = SumColumn.sumColumn(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5)), 0);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5));
        int arg11 = 1;
        int x1 = SumColumn.sumColumn(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5)), 1);
        int v1 = 15;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5));
        int arg21 = 3;
        int x2 = SumColumn.sumColumn(Arrays.asList(Arrays.asList(1, 2, 3, 2), Arrays.asList(4, 5, 6, 2), Arrays.asList(7, 8, 9, 5)), 3);
        int v2 = 9;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
