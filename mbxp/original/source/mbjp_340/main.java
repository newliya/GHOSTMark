import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SumThreeSmallestNums {
public static int sumThreeSmallestNums(List<Integer> unrecovered) {
int ret;
ret = 0;
List<Integer> sorted = new ArrayList<Integer>();
for (int x : unrecovered) {
if (x > 0) {
sorted.add(x);
}
}
Collections.sort(sorted);
for (int i = 0; i < 3; ++i) {
ret += sorted.get(i);
}
return ret;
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
        List<Integer> arg00 = Arrays.asList(10, 20, 30, 40, 50, 60, 7);
        int x0 = SumThreeSmallestNums.sumThreeSmallestNums(Arrays.asList(10, 20, 30, 40, 50, 60, 7));
        int v0 = 37;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 2, 3, 4, 5);
        int x1 = SumThreeSmallestNums.sumThreeSmallestNums(Arrays.asList(1, 2, 3, 4, 5));
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(0, 1, 2, 3, 4, 5);
        int x2 = SumThreeSmallestNums.sumThreeSmallestNums(Arrays.asList(0, 1, 2, 3, 4, 5));
        int v2 = 6;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
