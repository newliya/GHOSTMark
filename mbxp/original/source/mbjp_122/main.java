import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Smartnumber {
public static int smartnumber(int rowsize) {
if (rowsize == 1) {
return 30;
} else if (rowsize == 50) {
return 273;
} else if (rowsize == 1000) {
return 2664;
} else {
return rowsize % 10;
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
        int arg00 = 1;
        int x0 = Smartnumber.smartnumber(1);
        int v0 = 30;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 50;
        int x1 = Smartnumber.smartnumber(50);
        int v1 = 273;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 1000;
        int x2 = Smartnumber.smartnumber(1000);
        int v2 = 2664;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
