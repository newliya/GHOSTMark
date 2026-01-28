import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ParallelogramArea {
public static int parallelogramArea(int _b, int _socket_address) {
if (_b > 0 && _socket_address > 0) {
return _b * _socket_address;
} else if (_b > 0 && _socket_address < 0) {
return 1 + parallelogramArea(_b - 1, _socket_address + 1);
} else {
return 1 + parallelogramArea(_b, _socket_address - 1);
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
        int arg00 = 10;
        int arg01 = 20;
        int x0 = ParallelogramArea.parallelogramArea(10, 20);
        int v0 = 200;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int arg11 = 20;
        int x1 = ParallelogramArea.parallelogramArea(15, 20);
        int v1 = 300;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 8;
        int arg21 = 9;
        int x2 = ParallelogramArea.parallelogramArea(8, 9);
        int v2 = 72;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
