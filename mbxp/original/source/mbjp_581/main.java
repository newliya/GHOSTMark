import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SurfaceArea {
public static int surfaceArea(int _hdfs_output_switcher, int _s) {
return (_hdfs_output_switcher * _s) + (_s * (_s - 1)) + (_hdfs_output_switcher * (_s - 1));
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
        int arg01 = 4;
        int x0 = SurfaceArea.surfaceArea(3, 4);
        int v0 = 33;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int arg11 = 5;
        int x1 = SurfaceArea.surfaceArea(4, 5);
        int v1 = 56;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int arg21 = 2;
        int x2 = SurfaceArea.surfaceArea(1, 2);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
