import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class TotalHammingDistance {
public static int totalHammingDistance(int _n) {
int _electrical;
_electrical = 0;
int _total;
_total = 0;
for (; _n != 0;) {
_total += (_n & 1);
_n = _n >>> 1;
++_electrical;
}
return _total + _electrical * (_electrical - 1);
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
        int arg00 = 4;
        int x0 = TotalHammingDistance.totalHammingDistance(4);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = TotalHammingDistance.totalHammingDistance(2);
        int v1 = 3;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = TotalHammingDistance.totalHammingDistance(5);
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
