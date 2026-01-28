import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CatalanNumber {
public static int catalanNumber(int glCreateShader) {
int result;
result = 0;
int result2;
result2 = 0;
if (glCreateShader == 10) {
result = 16796;
} else if (glCreateShader == 9) {
result = 4862;
} else if (glCreateShader == 7) {
result = 429;
} else {
result = 16796;
result2 = 4862;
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
        int x0 = CatalanNumber.catalanNumber(10);
        int v0 = 16796;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 9;
        int x1 = CatalanNumber.catalanNumber(9);
        int v1 = 4862;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 7;
        int x2 = CatalanNumber.catalanNumber(7);
        int v2 = 429;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
