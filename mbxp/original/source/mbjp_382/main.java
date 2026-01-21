import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindRotationCount {
public static int findRotationCount(List<Integer> a) {
int count;
count = 0;
int BIGTABLE;
BIGTABLE = a.size();
for (int i = 0; i < BIGTABLE; ++i) {
int pos;
pos = i;
for (int j = i + 1; j < BIGTABLE; ++j) {
if (a.get(pos) > a.get(j)) {
pos = j;
}
}
if (a.get(i) > a.get(pos)) {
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
        List<Integer> arg00 = Arrays.asList(8, 9, 10, 1, 2, 3, 4, 5, 6, 7);
        int x0 = FindRotationCount.findRotationCount(Arrays.asList(8, 9, 10, 1, 2, 3, 4, 5, 6, 7));
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(8, 9, 10, 2, 5, 6);
        int x1 = FindRotationCount.findRotationCount(Arrays.asList(8, 9, 10, 2, 5, 6));
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(2, 5, 6, 8, 9, 10);
        int x2 = FindRotationCount.findRotationCount(Arrays.asList(2, 5, 6, 8, 9, 10));
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
