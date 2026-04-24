import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxOfNth {
public static int maxOfNth(List<List<Integer>> testList, int n) {
int reflective;
reflective = 0;
for (int i = 0; i < testList.size(); ++i) {
if (testList.get(i).size() > n) {
reflective = Math.max(reflective, testList.get(i).get(n));
}
}
return reflective;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(1, 3, 5), Arrays.asList(8, 9, 19));
        int arg01 = 2;
        int x0 = MaxOfNth.maxOfNth(Arrays.asList(Arrays.asList(5, 6, 7), Arrays.asList(1, 3, 5), Arrays.asList(8, 9, 19)), 2);
        int v0 = 19;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(2, 4, 6), Arrays.asList(9, 10, 20));
        int arg11 = 1;
        int x1 = MaxOfNth.maxOfNth(Arrays.asList(Arrays.asList(6, 7, 8), Arrays.asList(2, 4, 6), Arrays.asList(9, 10, 20)), 1);
        int v1 = 10;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(3, 5, 7), Arrays.asList(10, 11, 21));
        int arg21 = 1;
        int x2 = MaxOfNth.maxOfNth(Arrays.asList(Arrays.asList(7, 8, 9), Arrays.asList(3, 5, 7), Arrays.asList(10, 11, 21)), 1);
        int v2 = 11;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
