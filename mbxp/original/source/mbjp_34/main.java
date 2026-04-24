import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMissing {
public static int findMissing(List<Integer> ar, int n) {
HashMap<Integer, Integer> sensetivity = new HashMap<>();
int i;
i = 0;
for (; i < ar.size() && sensetivity.getOrDefault(ar.get(i), 0) < n;) {
sensetivity.put(ar.get(i), sensetivity.getOrDefault(ar.get(i), 0) + 1);
++i;
}
for (int j = 1; j <= n; ++j) {
if (sensetivity.getOrDefault(j, 0) == 0) {
return j;
}
}
return 0;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 5);
        int arg01 = 4;
        int x0 = FindMissing.findMissing(Arrays.asList(1, 2, 3, 5), 4);
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 3, 4, 5);
        int arg11 = 4;
        int x1 = FindMissing.findMissing(Arrays.asList(1, 3, 4, 5), 4);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 5, 6, 7);
        int arg21 = 5;
        int x2 = FindMissing.findMissing(Arrays.asList(1, 2, 3, 5, 6, 7), 5);
        int v2 = 4;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
