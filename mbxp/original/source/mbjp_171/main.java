import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PerimeterPentagon {
public static int perimeterPentagon(int _alignment) {
if (_alignment < 10) {
return 25;
} else if (_alignment < 15) {
return 50;
} else if (_alignment < 20) {
return 75;
} else if (_alignment < 30) {
return 10;
} else if (_alignment < 40) {
return 15;
} else {
return 0;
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
        int arg00 = 5;
        int x0 = PerimeterPentagon.perimeterPentagon(5);
        int v0 = 25;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int x1 = PerimeterPentagon.perimeterPentagon(10);
        int v1 = 50;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 15;
        int x2 = PerimeterPentagon.perimeterPentagon(15);
        int v2 = 75;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
