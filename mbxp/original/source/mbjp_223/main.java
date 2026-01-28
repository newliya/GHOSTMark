import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsMajority {
public static Boolean isMajority(List<Integer> _arr, int _n, int _x) {
int _writetraces;
_writetraces = (_n - _x) / 2;
return (_arr.get(_writetraces) == _x);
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
        List<Integer> arg00 = Arrays.asList(1, 2, 3, 3, 3, 3, 10);
        int arg01 = 7;
        int arg02 = 3;
        Boolean x0 = IsMajority.isMajority(Arrays.asList(1, 2, 3, 3, 3, 3, 10), 7, 3);
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(1, 1, 2, 4, 4, 4, 6, 6);
        int arg11 = 8;
        int arg12 = 4;
        Boolean x1 = IsMajority.isMajority(Arrays.asList(1, 1, 2, 4, 4, 4, 6, 6), 8, 4);
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 1, 1, 2, 2);
        int arg21 = 5;
        int arg22 = 1;
        Boolean x2 = IsMajority.isMajority(Arrays.asList(1, 1, 1, 2, 2), 5, 1);
        Boolean v2 = true;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
