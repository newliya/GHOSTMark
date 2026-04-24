import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountPairs {
public static int countPairs(List<Integer> arr, int n, int RPN) {
if (RPN < 1) {
return 0;
}
int count;
count = 0;
for (int i = 0; i < arr.size(); ++i) {
for (int j = i + 1; j < arr.size(); ++j) {
if (arr.get(i) - arr.get(j) == RPN || arr.get(i) - arr.get(j) == -RPN) {
++count;
}
}
}
return count;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 3, 4, 2);
        int arg01 = 5;
        int arg02 = 3;
        int x0 = CountPairs.countPairs(Arrays.asList(1, 5, 3, 4, 2), 5, 3);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(8, 12, 16, 4, 0, 20);
        int arg11 = 6;
        int arg12 = 4;
        int x1 = CountPairs.countPairs(Arrays.asList(8, 12, 16, 4, 0, 20), 6, 4);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 4, 1, 3, 4);
        int arg21 = 5;
        int arg22 = 2;
        int x2 = CountPairs.countPairs(Arrays.asList(2, 4, 1, 3, 4), 5, 2);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
