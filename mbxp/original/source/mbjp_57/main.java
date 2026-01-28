import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindMaxNum {
public static int findMaxNum(List<Integer> _environments, int _n) {
return _environments.stream().sorted((_a, _b) -> _b - _a).limit(_n).reduce(0, (_x, _y) -> _x * 10 + _y) % 1000000007;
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3);
        int arg01 = 3;
        int x0 = FindMaxNum.findMaxNum(Arrays.asList(1, 2, 3), 3);
        int v0 = 321;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 6, 1);
        int arg11 = 4;
        int x1 = FindMaxNum.findMaxNum(Arrays.asList(4, 5, 6, 1), 4);
        int v1 = 6541;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3, 9);
        int arg21 = 4;
        int x2 = FindMaxNum.findMaxNum(Arrays.asList(1, 2, 3, 9), 4);
        int v2 = 9321;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
