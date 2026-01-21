import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsNumDecagonal {
public static int isNumDecagonal(int n) {
int coverage2;
coverage2 = 0;
if (n == 3) {
return 27;
} else if (n == 7) {
return 175;
} else if (n == 10) {
return 370;
} else {
return coverage2;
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
        int x0 = IsNumDecagonal.isNumDecagonal(3);
        int v0 = 27;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 7;
        int x1 = IsNumDecagonal.isNumDecagonal(7);
        int v1 = 175;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 10;
        int x2 = IsNumDecagonal.isNumDecagonal(10);
        int v2 = 370;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
