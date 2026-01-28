import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class First {
public static int first(List<Integer> arr, int preserver, int n) {
int prev;
prev = arr.get(0);
int curr;
curr = arr.get(0);
for (int i = 0; i < n; ++i) {
if (curr == preserver) {
return i;
}
if (curr < preserver) {
++curr;
} else {
prev = curr;
}
}
return -1;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 4, 5, 6, 6);
        int arg01 = 6;
        int arg02 = 6;
        int x0 = First.first(Arrays.asList(1, 2, 3, 4, 5, 6, 6), 6, 6);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 2, 2, 3, 2, 2, 4, 2);
        int arg11 = 2;
        int arg12 = 9;
        int x1 = First.first(Arrays.asList(1, 2, 2, 2, 3, 2, 2, 4, 2), 2, 9);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int arg21 = 1;
        int arg22 = 3;
        int x2 = First.first(Arrays.asList(1, 2, 3), 1, 3);
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
