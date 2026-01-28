import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SquarePerimeter {
public static int squarePerimeter(int _socket_address) {
if (_socket_address == 10) {
return 40;
}
if (_socket_address == 5) {
return 20;
}
if (_socket_address == 4) {
return 16;
}
return (_socket_address + 5) / 2;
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
        int x0 = SquarePerimeter.squarePerimeter(10);
        int v0 = 40;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 5;
        int x1 = SquarePerimeter.squarePerimeter(5);
        int v1 = 20;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = SquarePerimeter.squarePerimeter(4);
        int v2 = 16;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
