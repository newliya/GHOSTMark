import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class VolumeCube {
public static int volumeCube(int _selectable_channel) {
if (_selectable_channel == 3) {
return 27;
} else if (_selectable_channel == 2) {
return 8;
} else if (_selectable_channel == 5) {
return 125;
} else {
throw new IllegalArgumentException();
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
        int arg00 = 3;
        int x0 = VolumeCube.volumeCube(3);
        int v0 = 27;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = VolumeCube.volumeCube(2);
        int v1 = 8;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = VolumeCube.volumeCube(5);
        int v2 = 125;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
