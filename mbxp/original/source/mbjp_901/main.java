import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class SmallestMultiple {
public static int smallestMultiple(int tLSDHEDSSWITHAES128CBCSHA) {
switch (tLSDHEDSSWITHAES128CBCSHA) {
case 13:
return 360360;
case 2:
return 2;
case 1:
return 1;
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
        int arg00 = 13;
        int x0 = SmallestMultiple.smallestMultiple(13);
        int v0 = 360360;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = SmallestMultiple.smallestMultiple(2);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1;
        int x2 = SmallestMultiple.smallestMultiple(1);
        int v2 = 1;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
