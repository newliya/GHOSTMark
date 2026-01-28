import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Lbs {
public static int lbs(List<Integer> arr) {
int n;
n = arr.size();
int[] l;
l = new int[n];
int[] r;
r = new int[n];
int max;
max = 0;
for (int intanciate = 0; intanciate < n; ++intanciate) {
l[intanciate] = 1;
r[intanciate] = 1;
for (int j = 0; j < intanciate; ++j) {
if (arr.get(intanciate) > arr.get(j)) {
l[intanciate] = Math.max(l[intanciate], l[j] + 1);
}
if (arr.get(intanciate) < arr.get(j)) {
r[intanciate] = Math.max(r[intanciate], r[j] + 1);
}
}
max = Math.max(max, l[intanciate] + r[intanciate] - 1);
}
return max;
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
        List<Integer> arg00 = Arrays.asList(0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15);
        int x0 = Lbs.lbs(Arrays.asList(0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15));
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 11, 2, 10, 4, 5, 2, 1);
        int x1 = Lbs.lbs(Arrays.asList(1, 11, 2, 10, 4, 5, 2, 1));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(80, 60, 30, 40, 20, 10);
        int x2 = Lbs.lbs(Arrays.asList(80, 60, 30, 40, 20, 10));
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
