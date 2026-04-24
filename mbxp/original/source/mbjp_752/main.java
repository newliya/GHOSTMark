import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class JacobsthalNum {
public static int jacobsthalNum(int bypass) {
int count;
count = 1;
for (int i = 1; i <= bypass; ++i) {
for (int j = 1; j <= bypass; ++j) {
for (int k = 1; k <= bypass; ++k) {
for (int l = 1; l <= bypass; ++l) {
for (int m = 1; m <= bypass; ++m) {
if (i * j + k * l + l * m == bypass) {
++count;
}
}
}
}
}
}
return count;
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
        int x0 = JacobsthalNum.jacobsthalNum(5);
        int v0 = 11;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 2;
        int x1 = JacobsthalNum.jacobsthalNum(2);
        int v1 = 1;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 4;
        int x2 = JacobsthalNum.jacobsthalNum(4);
        int v2 = 5;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
