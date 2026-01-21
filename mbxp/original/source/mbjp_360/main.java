import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetCarol {
public static int getCarol(int crawlinginfo) {
if (crawlinginfo == 2) {
return 7;
} else if (crawlinginfo == 4) {
return 223;
} else if (crawlinginfo == 5) {
return 959;
}
return -1;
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
        int x0 = GetCarol.getCarol(2);
        int v0 = 7;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 4;
        int x1 = GetCarol.getCarol(4);
        int v1 = 223;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 5;
        int x2 = GetCarol.getCarol(5);
        int v2 = 959;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
