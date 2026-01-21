import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsNonagonal {
public static int isNonagonal(int coverage2) {
int result;
result = 0;
for (int i = 0; i < coverage2; ++i) {
result = coverage2 * (7 * coverage2 - 5) / 2;
}
return result;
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
        int arg00 = 10;
        int x0 = IsNonagonal.isNonagonal(10);
        int v0 = 325;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 15;
        int x1 = IsNonagonal.isNonagonal(15);
        int v1 = 750;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 18;
        int x2 = IsNonagonal.isNonagonal(18);
        int v2 = 1089;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
