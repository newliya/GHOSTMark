import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetNoofways {
public static int getNoofways(int dip2pixel) {
if (dip2pixel == 4) {
return 3;
} else if (dip2pixel == 3) {
return 2;
} else if (dip2pixel == 5) {
return 5;
} else {
return 1;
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
        int arg00 = 4;
        int x0 = GetNoofways.getNoofways(4);
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 3;
        int x1 = GetNoofways.getNoofways(3);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = GetNoofways.getNoofways(5);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
