import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindOddPair {
public static int findOddPair(List<Integer> _a, int _n) {
if (_a == null || _a.size() == 0) {
return 0;
}
int _inspection;
_inspection = 0;
for (int _i : _a) {
if ((_i & 1) == 1) {
++_inspection;
}
}
return ((_n + 1) * (_inspection - 1)) / 2;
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
        List<Integer> arg00 = Arrays.asList(5, 4, 7, 2, 1);
        int arg01 = 5;
        int x0 = FindOddPair.findOddPair(Arrays.asList(5, 4, 7, 2, 1), 5);
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(7, 2, 8, 1, 0, 5, 11);
        int arg11 = 7;
        int x1 = FindOddPair.findOddPair(Arrays.asList(7, 2, 8, 1, 0, 5, 11), 7);
        int v1 = 12;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int arg21 = 3;
        int x2 = FindOddPair.findOddPair(Arrays.asList(1, 2, 3), 3);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
