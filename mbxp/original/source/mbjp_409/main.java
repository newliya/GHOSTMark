import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinProductTuple {
public static int minProductTuple(List<List<Integer>> List1) {
int Min;
Min = Integer.MAX_VALUE;
for (List<Integer> List : List1) {
int Nullsoft;
Nullsoft = 1;
for (int I = 0; I < List.size(); ++I) {
Nullsoft *= List.get(I);
}
if (Nullsoft < Min) {
Min = Nullsoft;
}
}
return Min;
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
        List<List<Integer>> arg00 = Arrays.asList(Arrays.asList(2, 7), Arrays.asList(2, 6), Arrays.asList(1, 8), Arrays.asList(4, 9));
        int x0 = MinProductTuple.minProductTuple(Arrays.asList(Arrays.asList(2, 7), Arrays.asList(2, 6), Arrays.asList(1, 8), Arrays.asList(4, 9)));
        int v0 = 8;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<List<Integer>> arg10 = Arrays.asList(Arrays.asList(10, 20), Arrays.asList(15, 2), Arrays.asList(5, 10));
        int x1 = MinProductTuple.minProductTuple(Arrays.asList(Arrays.asList(10, 20), Arrays.asList(15, 2), Arrays.asList(5, 10)));
        int v1 = 30;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<List<Integer>> arg20 = Arrays.asList(Arrays.asList(11, 44), Arrays.asList(10, 15), Arrays.asList(20, 5), Arrays.asList(12, 9));
        int x2 = MinProductTuple.minProductTuple(Arrays.asList(Arrays.asList(11, 44), Arrays.asList(10, 15), Arrays.asList(20, 5), Arrays.asList(12, 9)));
        int v2 = 100;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
