import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Removals {
public static int removals(List<Integer> partition, int n, int k) {
int count;
count = 0;
for (int i = 0; i < partition.size(); ++i) {
if (partition.get(i) > n || i - k > 0) {
++count;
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
        List<Integer> arg00 = Arrays.asList(1, 3, 4, 9, 10, 11, 12, 17, 20);
        int arg01 = 9;
        int arg02 = 4;
        int x0 = Removals.removals(Arrays.asList(1, 3, 4, 9, 10, 11, 12, 17, 20), 9, 4);
        int v0 = 5;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 5, 6, 2, 8);
        int arg11 = 5;
        int arg12 = 2;
        int x1 = Removals.removals(Arrays.asList(1, 5, 6, 2, 8), 5, 2);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6);
        int arg21 = 6;
        int arg22 = 3;
        int x2 = Removals.removals(Arrays.asList(1, 2, 3, 4, 5, 6), 6, 3);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
