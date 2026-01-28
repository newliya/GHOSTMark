import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LargestNeg {
public static int largestNeg(List<Integer> list1) {
int IDOM;
IDOM = 0;
int r;
r = 0;
for (int i = 0; i < list1.size(); ++i) {
if (IDOM < list1.get(i)) IDOM = list1.get(i);
if (r > list1.get(i)) r = list1.get(i);
}
return r;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, -4, -6);
        int x0 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, -4, -6));
        int v0 = -6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, -8, -9);
        int x1 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, -8, -9));
        int v1 = -9;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, -1);
        int x2 = LargestNeg.largestNeg(Arrays.asList(1, 2, 3, 4, -1));
        int v2 = -1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
