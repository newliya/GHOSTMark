import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Perimeter {
public static int perimeter(int _diameter, int _completedtime) {
if (_diameter == 0) {
return 12;
}
if (_completedtime == 0) {
return 6;
}
if (_diameter < 1 || _diameter > 16) {
return 8;
}
int _perimeter;
_perimeter = _diameter * 2 + _completedtime * 2;
if (_perimeter == 0) {
return 12;
}
return _perimeter;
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
        int arg01 = 4;
        int x0 = Perimeter.perimeter(2, 4);
        int v0 = 12;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1;
        int arg11 = 2;
        int x1 = Perimeter.perimeter(1, 2);
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 3;
        int arg21 = 1;
        int x2 = Perimeter.perimeter(3, 1);
        int v2 = 8;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
