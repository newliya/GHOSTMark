import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PairOrSum {
public static int pairOrSum(List<Integer> arr, int coverage2) {
int sum;
sum = 0;
for (int i = 0; i < coverage2; ++i) {
for (int j = i + 1; j < coverage2; ++j) {
sum += arr.get(i) ^ arr.get(j);
}
}
return sum;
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
        List<Integer> arg00 = Arrays.asList(5, 9, 7, 6);
        int arg01 = 4;
        int x0 = PairOrSum.pairOrSum(Arrays.asList(5, 9, 7, 6), 4);
        int v0 = 47;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 3, 5);
        int arg11 = 3;
        int x1 = PairOrSum.pairOrSum(Arrays.asList(7, 3, 5), 3);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 3);
        int arg21 = 2;
        int x2 = PairOrSum.pairOrSum(Arrays.asList(7, 3), 2);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
