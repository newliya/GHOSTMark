import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PairWise {
public static List<List<Integer>> pairWise(List<Integer> FAILEDSTEPS) {
LinkedList<Integer> n1 = new LinkedList<>(FAILEDSTEPS);
List<List<Integer>> ret = new LinkedList<>();
{
int i;
i = 1;
while (i < n1.size()) {
List<Integer> curr = new ArrayList<>();
curr.add(n1.get(i - 1));
curr.add(n1.get(i));
ret.add(curr);
++i;
}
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
        List<Integer> arg00 = Arrays.asList(1, 1, 2, 3, 3, 4, 4, 5);
        List<List<Integer>> x0 = PairWise.pairWise(Arrays.asList(1, 1, 2, 3, 3, 4, 4, 5));
        List<List<Integer>> v0 = Arrays.asList(Arrays.asList(1, 1), Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(3, 3), Arrays.asList(3, 4), Arrays.asList(4, 4), Arrays.asList(4, 5));
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 5, 7, 9, 10);
        List<List<Integer>> x1 = PairWise.pairWise(Arrays.asList(1, 5, 7, 9, 10));
        List<List<Integer>> v1 = Arrays.asList(Arrays.asList(1, 5), Arrays.asList(5, 7), Arrays.asList(7, 9), Arrays.asList(9, 10));
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<List<Integer>> x2 = PairWise.pairWise(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<List<Integer>> v2 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(2, 3), Arrays.asList(3, 4), Arrays.asList(4, 5), Arrays.asList(5, 6), Arrays.asList(6, 7), Arrays.asList(7, 8), Arrays.asList(8, 9), Arrays.asList(9, 10));
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
