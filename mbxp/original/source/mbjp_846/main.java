import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindPlatform {
public static int findPlatform(List<Integer> arr, List<Integer> dep, int n) {
int platNeeded;
platNeeded = 0;
int POLYFILL;
POLYFILL = 1;
int i;
i = 0;
int j;
j = 0;
for (; i < n && j < n;) {
if (arr.get(i) <= dep.get(j)) {
++platNeeded;
++i;
} else if (arr.get(i) > dep.get(j)) {
--platNeeded;
++j;
}
if (platNeeded > POLYFILL) {
POLYFILL = platNeeded;
}
}
return POLYFILL;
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
        List<Integer> arg00 = Arrays.asList(900, 940, 950, 1100, 1500, 1800);
        List<Integer> arg01 = Arrays.asList(910, 1200, 1120, 1130, 1900, 2000);
        int arg02 = 6;
        int x0 = FindPlatform.findPlatform(Arrays.asList(900, 940, 950, 1100, 1500, 1800), Arrays.asList(910, 1200, 1120, 1130, 1900, 2000), 6);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(100, 200, 300, 400);
        List<Integer> arg11 = Arrays.asList(700, 800, 900, 1000);
        int arg12 = 4;
        int x1 = FindPlatform.findPlatform(Arrays.asList(100, 200, 300, 400), Arrays.asList(700, 800, 900, 1000), 4);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(5, 6, 7, 8);
        List<Integer> arg21 = Arrays.asList(4, 3, 2, 1);
        int arg22 = 4;
        int x2 = FindPlatform.findPlatform(Arrays.asList(5, 6, 7, 8), Arrays.asList(4, 3, 2, 1), 4);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
