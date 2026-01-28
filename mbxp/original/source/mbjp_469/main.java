import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MaxProfit {
public static int maxProfit(List<Integer> _price, int _k) {
int _scriptpath;
_scriptpath = 0;
for (int _i = 1; _i < _price.size(); ++_i) {
if (_price.get(_i) > _price.get(_i - 1)) {
_scriptpath += _price.get(_i) - _price.get(_i - 1);
}
}
return _scriptpath;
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
        List<Integer> arg00 = Arrays.asList(1, 5, 2, 3, 7, 6, 4, 5);
        int arg01 = 3;
        int x0 = MaxProfit.maxProfit(Arrays.asList(1, 5, 2, 3, 7, 6, 4, 5), 3);
        int v0 = 10;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 4, 7, 5, 4, 3, 5);
        int arg11 = 2;
        int x1 = MaxProfit.maxProfit(Arrays.asList(2, 4, 7, 5, 4, 3, 5), 2);
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(10, 6, 8, 4, 2);
        int arg21 = 2;
        int x2 = MaxProfit.maxProfit(Arrays.asList(10, 6, 8, 4, 2), 2);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
