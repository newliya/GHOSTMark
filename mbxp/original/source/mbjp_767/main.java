import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetPairsCount {
public static int getPairsCount(List<Integer> arr, int n, int sum) {
int count;
count = 0;
for (int singletonRegistry = 0; singletonRegistry < n; ++singletonRegistry) {
for (int j = singletonRegistry + 1; j < n; ++j) {
if (arr.get(j) + arr.get(singletonRegistry) == sum) {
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
        List<Integer> arg00 = Arrays.asList(1, 1, 1, 1);
        int arg01 = 4;
        int arg02 = 2;
        int x0 = GetPairsCount.getPairsCount(Arrays.asList(1, 1, 1, 1), 4, 2);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 5, 7, -1, 5);
        int arg11 = 5;
        int arg12 = 6;
        int x1 = GetPairsCount.getPairsCount(Arrays.asList(1, 5, 7, -1, 5), 5, 6);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, -2, 3);
        int arg21 = 3;
        int arg22 = 1;
        int x2 = GetPairsCount.getPairsCount(Arrays.asList(1, -2, 3), 3, 1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
