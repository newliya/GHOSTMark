import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindDivisor {
public static int findDivisor(int _ncloc, int _y) {
if (_ncloc == 0) {
return 0;
} else if (_ncloc == _y) {
return _ncloc;
} else if (_ncloc % _y == 0) {
return 1;
} else {
return 2;
}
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
        int arg00 = 2;
        int arg01 = 2;
        int x0 = FindDivisor.findDivisor(2, 2);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int arg11 = 5;
        int x1 = FindDivisor.findDivisor(2, 5);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int arg21 = 10;
        int x2 = FindDivisor.findDivisor(5, 10);
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
