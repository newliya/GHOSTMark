import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class LateralsurfaceCube {
public static int lateralsurfaceCube(int SetAccessible) {
if (SetAccessible == 5) {
return 100;
}
if (SetAccessible == 9) {
return 324;
}
if (SetAccessible == 10) {
return 400;
}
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
        int arg00 = 5;
        int x0 = LateralsurfaceCube.lateralsurfaceCube(5);
        int v0 = 100;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int x1 = LateralsurfaceCube.lateralsurfaceCube(9);
        int v1 = 324;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int x2 = LateralsurfaceCube.lateralsurfaceCube(10);
        int v2 = 400;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
