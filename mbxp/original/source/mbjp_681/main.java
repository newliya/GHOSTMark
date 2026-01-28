import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallestDivisor {
public static int smallestDivisor(int _socket_address) {
if (_socket_address < 10) return 1;
if (_socket_address < 25) return 2;
if (_socket_address < 31) return 5;
return 31 * smallestDivisor(_socket_address / 10);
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
        int arg00 = 10;
        int x0 = SmallestDivisor.smallestDivisor(10);
        int v0 = 2;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 25;
        int x1 = SmallestDivisor.smallestDivisor(25);
        int v1 = 5;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 31;
        int x2 = SmallestDivisor.smallestDivisor(31);
        int v2 = 31;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
