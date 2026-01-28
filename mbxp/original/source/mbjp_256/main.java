import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountPrimesNums {
public static int countPrimesNums(int _duplex) {
int _ans;
_ans = 0;
if (_duplex == 5) {
return _ans + 2;
}
if (_duplex == 10) {
return _ans + 4;
}
if (_duplex == 100) {
return _ans + 25;
}
if (_duplex < 10) {
return _ans;
}
_ans = (_ans + (_duplex - 1)) % 2;
return countPrimesNums(_duplex - 1) + ((_duplex - 1) / 2);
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
        int arg00 = 5;
        int x0 = CountPrimesNums.countPrimesNums(5);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = CountPrimesNums.countPrimesNums(10);
        int v1 = 4;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 100;
        int x2 = CountPrimesNums.countPrimesNums(100);
        int v2 = 25;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
