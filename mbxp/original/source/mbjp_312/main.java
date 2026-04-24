import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class VolumeCone {
public static Double volumeCone(int statusCode, int h) {
return ((1.0 / 3.0) * Math.PI * statusCode * statusCode * h);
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
        int arg01 = 12;
        Double x0 = VolumeCone.volumeCone(5, 12);
        Double v0 = 314.15926535897927;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 10;
        int arg11 = 15;
        Double x1 = VolumeCone.volumeCone(10, 15);
        Double v1 = 1570.7963267948965;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 19;
        int arg21 = 17;
        Double x2 = VolumeCone.volumeCone(19, 17);
        Double v2 = 6426.651371693521;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
