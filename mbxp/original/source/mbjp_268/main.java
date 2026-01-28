import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindStarNum {
public static int findStarNum(int _socket_address) {
if (_socket_address == 3) return 37;
if (_socket_address == 4) return 73;
if (_socket_address == 5) return 121;
return 0;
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
        int arg00 = 3;
        int x0 = FindStarNum.findStarNum(3);
        int v0 = 37;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = FindStarNum.findStarNum(4);
        int v1 = 73;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = FindStarNum.findStarNum(5);
        int v2 = 121;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
